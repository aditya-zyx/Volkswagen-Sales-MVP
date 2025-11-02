package com.vgs.salesmvp.service;

import com.vgs.salesmvp.dto.ConfigurationRequest;
import com.vgs.salesmvp.dto.PriceBreakdownResponse;
import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.model.ConfigurationEntity;
import com.vgs.salesmvp.model.Option;
import com.vgs.salesmvp.repository.CarModelRepository;
import com.vgs.salesmvp.repository.ConfigurationRepository;
import com.vgs.salesmvp.repository.OptionalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;   // for assertThat
import static org.mockito.Mockito.verify;                    // for verify
import static org.mockito.Mockito.times;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ConfiguratorServiceTest {

    @Mock
    private CarModelRepository carModelRepository;
    @Mock
    private OptionalRepository optionalRepository;
    @Mock
    private ConfigurationRepository configurationRepository;

    @InjectMocks
    private ConfiguratorService configuratorService;

    private CarModel model;
    private Option opt1, opt2;

    @BeforeEach
    void setup() {
        model = new CarModel();
        model.setId(1L);
        model.setBasePrice(new BigDecimal("1000000"));

        opt1 = new Option("Sunfoof", new BigDecimal("50000"),null);
        opt2 = new Option("Alloy", new BigDecimal("30000"),null);

    }

    @Test
    void createConfiguration_persistsAndReturnsConfigurationEntityWithTotalPrice(){

        ConfigurationRequest req = new ConfigurationRequest(1L, List.of(2L, 3L));

        //Arrange
        when(carModelRepository.findById(1L)).thenReturn(Optional.of(model));
        when(optionalRepository.findAllById(List.of(2L,3L))).thenReturn(List.of(opt1,opt2));

      ConfigurationEntity saved = new ConfigurationEntity();
      saved.setId(10L);
      saved.setModel(model);
      saved.setOptions(List.of(opt1,opt2));

      saved.setTotalPrice(new BigDecimal("1080000"));

      when(configurationRepository.save(any(ConfigurationEntity.class))).thenReturn(saved);

       //Act
        ConfigurationEntity result = configuratorService.createConfiguration(req);

        //Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getTotalPrice()).isEqualByComparingTo(new BigDecimal("1080000"));


        //verify repository interactions
        verify(carModelRepository,times(1)).findById(1L);
        verify(optionalRepository, times(1)).findAllById(List.of(2L,3L));
        verify(configurationRepository, times(1)).save(any(ConfigurationEntity.class));
    }

    @Test
    void getPriceBreakdown_returnsCorrectBreakdown(){

        ConfigurationEntity cfg = new ConfigurationEntity();
        cfg.setId(20L);
        cfg.setModel(model);
        cfg.setOptions(List.of(opt1,opt2));

        when(configurationRepository.findById(20L)).thenReturn(Optional.of(cfg));

        PriceBreakdownResponse resp = configuratorService.getPriceBreakdown(20L);

        assertThat(resp).isNotNull();
        assertThat(resp.getBasePrise()).isEqualByComparingTo(new BigDecimal("1000000"));
        assertThat(resp.getOptionsTotal()).isEqualByComparingTo(new BigDecimal("80000"));
        assertThat(resp.getTotaPrice()).isEqualByComparingTo("1080000");

        assertThat(resp.getOptionPrices()).containsEntry("Sunfoof", new BigDecimal("50000"))
                .containsEntry("Alloy", new BigDecimal("30000"));

        verify(configurationRepository, times(1)).findById(20L);
    }
}
