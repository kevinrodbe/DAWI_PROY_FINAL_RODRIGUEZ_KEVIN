package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;

public interface IChargeConceptMapper {

    void updateEntity(ChargeConceptEntity concept, ChargeConceptRequestDTO request);

    ChargeConceptResponseDTO toResponse(ChargeConceptEntity concept);
}
