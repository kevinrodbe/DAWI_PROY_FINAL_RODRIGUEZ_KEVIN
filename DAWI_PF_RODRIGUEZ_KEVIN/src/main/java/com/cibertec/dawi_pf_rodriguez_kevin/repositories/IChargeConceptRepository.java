package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IChargeConceptRepository extends JpaRepository<ChargeConceptEntity, Long> {

    List<ChargeConceptEntity> findAllByOrderByNameAsc();

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
