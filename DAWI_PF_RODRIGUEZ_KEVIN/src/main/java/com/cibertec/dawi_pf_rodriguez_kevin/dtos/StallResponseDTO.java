package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.OwnerType;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class StallResponseDTO {

    private final Long id;
    private final String code;
    private final String description;
    private final Long memberId;
    private final OwnerType ownerType;
    private final String ownerName;
}
