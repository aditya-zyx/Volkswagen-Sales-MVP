package com.vgs.salesmvp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.service.CarModelService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Web slice test for controller only
@WebMvcTest(controllers = CarModelController.class)
class CarModelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CarModelService carModelService;

    private final ObjectMapper om = new ObjectMapper();

    private CarModel sampleModel(Long id, String name, BigDecimal basePrice, String region) {
        CarModel m = new CarModel();
        m.setId(id);
        m.setName(name);
        m.setBasePrice(basePrice);
        m.setRegion(region);
        return m;
    }

    @Test
    void listModels_returnsOk_andArray() throws Exception {
        CarModel m1 = sampleModel(1L, "Polo", new BigDecimal("800000"), "IN");
        CarModel m2 = sampleModel(2L, "Virtus", new BigDecimal("1150000"), "IN");

        Mockito.when(carModelService.getAllModels()).thenReturn(List.of(m1, m2));

        mockMvc.perform(get("/api/models").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Polo"));
    }

    @Test
    void listModels_withRegion_callsServiceAndReturns() throws Exception {
        CarModel m = sampleModel(3L, "Audi A3", new BigDecimal("4200000"), "EU");
        Mockito.when(carModelService.getModelsByRegion("EU")).thenReturn(List.of(m));

        mockMvc.perform(get("/api/models").param("region", "EU").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].region").value("EU"));

        // also ensure service method used when region param provided
        Mockito.verify(carModelService).getModelsByRegion("EU");
    }

    @Test
    void getModel_found_returnsOk() throws Exception {
        CarModel m = sampleModel(10L, "Test Model", new BigDecimal("1000000"), "IN");
        Mockito.when(carModelService.getModelById(10L)).thenReturn(Optional.of(m));

        mockMvc.perform(get("/api/models/10").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.name").value("Test Model"));
    }

    @Test
    void getModel_notFound_returns404() throws Exception {
        Mockito.when(carModelService.getModelById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/models/99").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void createModel_returnsCreated_withLocation() throws Exception {
        CarModel toSave = sampleModel(null, "New Model", new BigDecimal("1200000"), "IN");
        CarModel saved = sampleModel(55L, "New Model", new BigDecimal("1200000"), "IN");

        Mockito.when(carModelService.saveModel(any(CarModel.class))).thenReturn(saved);

        mockMvc.perform(post("/api/models")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(toSave)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/models/55"))
                .andExpect(jsonPath("$.id").value(55))
                .andExpect(jsonPath("$.name").value("New Model"));
    }

    @Test
    void byRegion_endpoint_returnsList() throws Exception {
        CarModel m = sampleModel(7L, "Skoda Kushaq", new BigDecimal("1050000"), "IN");
        Mockito.when(carModelService.getByRegion("IN")).thenReturn(List.of(m));

        mockMvc.perform(get("/api/models/by-region").param("region", "IN").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Skoda Kushaq"));

        Mockito.verify(carModelService).getByRegion("IN");
    }

    @Test
    void deleteModel_returnsNoContent() throws Exception {
        // no need to stub delete; just ensure controller returns 204
        mockMvc.perform(delete("/api/models/123"))
                .andExpect(status().isNoContent());

        Mockito.verify(carModelService).deleteModel(123L);
    }
    @TestConfiguration
    static class TestConfig1 {

        @Bean
        public CarModelService carModelService(){
            return Mockito.mock(CarModelService.class);
        }
    }
}
