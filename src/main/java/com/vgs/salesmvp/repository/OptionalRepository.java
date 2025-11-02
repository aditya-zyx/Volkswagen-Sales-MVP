package com.vgs.salesmvp.repository;

import com.vgs.salesmvp.model.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptionalRepository extends JpaRepository<Option,Long> {
}
