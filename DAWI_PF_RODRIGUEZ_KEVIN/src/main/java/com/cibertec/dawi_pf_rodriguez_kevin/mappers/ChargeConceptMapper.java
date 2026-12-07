package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import org.springframework.stereotype.Component;

@Component
public class ChargeConceptMapper implements IChargeConceptMapper {

    @Override
    public void updateEntity(ChargeConceptEntity concept, ChargeConceptRequestDTO request) {
        concept.setName(request.getName().trim());
        concept.setDescription(request.getDescription());
    }

    @Override
    public ChargeConceptResponseDTO toResponse(ChargeConceptEntity concept) {
        return ChargeConceptResponseDTO.builder()
                .id(concept.getId())
                .name(concept.getName())
                .description(concept.getDescription())
                .build();
    }
}
