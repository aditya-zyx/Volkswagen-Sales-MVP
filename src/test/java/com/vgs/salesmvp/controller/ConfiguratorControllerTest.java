package com.vgs.salesmvp.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vgs.salesmvp.dto.ConfigurationRequest;
import com.vgs.salesmvp.dto.PriceBreakdownResponse;
import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.model.ConfigurationEntity;
import com.vgs.salesmvp.service.ConfiguratorService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.assertj.core.api.Assertions.assertThat;


@WebMvcTest(controllers = ConfiguratorController.class)
public class ConfiguratorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ConfiguratorService configuratorService;

    private final ObjectMapper om = new ObjectMapper();

    @Test
    void createConfiguration_returnsCreated() throws Exception{

        ConfigurationEntity saved = new ConfigurationEntity();
        CarModel carModel = new CarModel();
        saved.setId(5L);
        saved.setModel(carModel);
        saved.setTotalPrice(new BigDecimal("1080000"));

        Mockito.when(configuratorService.createConfiguration(any(ConfigurationRequest.class)))
                .thenReturn(saved);

        var req = new ConfigurationRequest(1L, List.of(2L,3L));
        String jsonReq = om.writeValueAsString(req);

        // Act
        MvcResult result = mockMvc.perform(post("/api/configurator")        // use no trailing slash
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonReq))
                .andExpect(status().isCreated())                          // expect 201
                // Location header may be absolute or relative; check it contains path + id
                .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/api/configurator/5")))
                .andReturn();

        // Additional assertion: response body contains id and totalPrice (tolerant to naming)
        String content = result.getResponse().getContentAsString();
        JsonNode root = om.readTree(content);
        // id should be present
        assertThat(root.path("id").asLong()).isEqualTo(5L);

        // total price field: tolerate both "totalPrice" and "totaPrice" (handle project typos)
        BigDecimal price = null;
        if (!root.path("totalPrice").isMissingNode()) {
            price = new BigDecimal(root.path("totalPrice").asText());
        } else if (!root.path("totaPrice").isMissingNode()) {
            price = new BigDecimal(root.path("totaPrice").asText());
        } else if (!root.path("total_price").isMissingNode()) {
            price = new BigDecimal(root.path("total_price").asText());
        }
        assertThat(price).isEqualByComparingTo(new BigDecimal("1080000"));


    }

    @Test
    void getPriceBreakdown_returnsOk() throws Exception{

        PriceBreakdownResponse resp = new PriceBreakdownResponse();
        resp.setBasePrise(new BigDecimal("1000000"));
        resp.setOptionsTotal(new BigDecimal("80000"));
        resp.setTotaPrice(new BigDecimal("1080000"));
        resp.setOptionPrices(Map.of("Sunroof", new BigDecimal("50000")));

        Mockito.when(configuratorService.getPriceBreakdown(5L)).thenReturn(resp);

        mockMvc.perform(get("/api/configurator/5/price")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totaPrice").value(1080000))
                .andExpect(jsonPath("$.optionPrices.Sunroof").value(50000))
                .andExpect(jsonPath("$.basePrise").value(1000000))
                .andExpect(jsonPath("$.optionsTotal").value(80000));
    }

    @TestConfiguration
    static class TestConfig{

        @Bean
        public ConfiguratorService configuratorService(){
            return Mockito.mock(ConfiguratorService.class);
        }
    }
}
