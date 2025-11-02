package com.vgs.salesmvp.service;

import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.repository.CarModelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;   // for assertThat
import static org.mockito.Mockito.verify;                    // for verify
import static org.mockito.Mockito.times;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class CarModelServiceTest {

    @Mock
    private CarModelRepository carModelRepository;

    @InjectMocks
    private CarModelService carModelService;

    private CarModel sample;

    @BeforeEach
    void setup(){
        sample = new CarModel();
        sample.setId(1L);
        sample.setName("Test Model");
        sample.setBasePrice(new BigDecimal("10000000"));
        sample.setRegion("IN");
    }

    @Test
    void getAllModels_returnList(){
        //Arrange
        when(carModelRepository.findAll()).thenReturn(List.of(sample));

         var result = carModelService.getAllModels();

         assertThat(result).isNotNull().hasSize(1);
         assertThat(result.get(0).getName()).isEqualTo("Test Model");
         verify(carModelRepository,times(1)).findAll();
    }
    @Test
    void getModelById_found() {
        when(carModelRepository.findById(1L)).thenReturn(Optional.of(sample));

        var opt = carModelService.getModelById(1L);

        assertThat(opt).isPresent();
        assertThat(opt.get().getBasePrice()).isEqualTo(new BigDecimal("10000000"));
        verify(carModelRepository).findById(1L);
    }
    @Test
    void saveModel_callsRepository(){
        when(carModelRepository.save(any(CarModel.class))).thenReturn(sample);

        var saved = carModelService.saveModel(sample);

        assertThat(saved.getId()).isEqualTo(1L);
        verify(carModelRepository).save(sample);
    }

    @Test
    void getByRegion_callsByRegion(){
        when(carModelRepository.findByRegion("IN")).thenReturn(List.of(sample));

        var list = carModelService.getByRegion("IN");

        assertThat(list).isNotNull().hasSize(1);
        assertThat(list.get(0).getRegion()).isEqualTo("IN");
        verify(carModelRepository,times(1)).findByRegion("IN");
    }
    @Test
    void deleteModel_callsDeleteById(){
        doNothing().when(carModelRepository).deleteById(1L);

        carModelService.deleteModel(1L);
        verify(carModelRepository).deleteById(1L);
    }

}
