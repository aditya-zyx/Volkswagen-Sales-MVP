package com.vgs.salesmvp.repository;

import com.vgs.salesmvp.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeadRepository extends JpaRepository<Lead,Long> {
    // Option A (recommended): property traversal with underscore
    List<Lead> findByDealer_Id(Long dealerId);

}
