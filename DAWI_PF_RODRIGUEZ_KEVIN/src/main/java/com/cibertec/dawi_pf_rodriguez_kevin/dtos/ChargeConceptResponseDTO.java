package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ChargeConceptResponseDTO {

    private final Long id;
    private final String name;
    private final String description;
}
