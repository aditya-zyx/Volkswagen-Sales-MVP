package com.vgs.salesmvp.service;

import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.repository.CarModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarModelService {

    private CarModelRepository carModelRepository;

    public CarModelService(CarModelRepository carModelRepository) {
        this.carModelRepository = carModelRepository;
    }

    public List<CarModel> getAllModels(){
            return  carModelRepository.findAll();
    }

    public List<CarModel> getModelsByRegion(String region){
        return carModelRepository.findByRegion(region);
    }

    public Optional<CarModel> getModelById(Long id){
        return carModelRepository.findById(id);
    }

    public CarModel saveModel(CarModel model){
        CarModel save = carModelRepository.save(model);
        return save;

    }
    public List<CarModel> getByRegion(String region) {
        return carModelRepository.findByRegion(region);
    }

    public void deleteModel(Long id){
      carModelRepository.deleteById(id);
    }
}
