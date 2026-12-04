package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMemberRepository extends JpaRepository<MemberEntity, Long> {

    List<MemberEntity> findAllByOrderByLastNameAscFirstNameAsc();

    boolean existsByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumberAndIdNot(String documentNumber, Long id);
}
