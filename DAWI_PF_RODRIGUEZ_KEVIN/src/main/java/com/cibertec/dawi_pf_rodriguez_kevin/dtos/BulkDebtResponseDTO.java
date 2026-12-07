package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class BulkDebtResponseDTO {

    private final int created;
    private final int skipped;
}
