package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;

import java.util.List;

public interface IChargeConceptService {

    List<ChargeConceptResponseDTO> findAll();

    ChargeConceptResponseDTO create(ChargeConceptRequestDTO request);

    ChargeConceptResponseDTO update(Long id, ChargeConceptRequestDTO request);
}
