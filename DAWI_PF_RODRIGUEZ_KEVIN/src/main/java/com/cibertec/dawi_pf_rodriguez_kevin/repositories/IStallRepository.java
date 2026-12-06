package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IStallRepository extends JpaRepository<StallEntity, Long> {

    @EntityGraph(attributePaths = "member")
    List<StallEntity> findAllByOrderByCodeAsc();

    @EntityGraph(attributePaths = "member")
    List<StallEntity> findByMemberIsNotNullOrderByCodeAsc();

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);
}
