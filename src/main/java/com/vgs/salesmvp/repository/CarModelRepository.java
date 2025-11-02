package com.vgs.salesmvp.repository;

import com.vgs.salesmvp.model.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarModelRepository extends JpaRepository<CarModel,Long> {
    List<CarModel> findByRegion(String region);
}
