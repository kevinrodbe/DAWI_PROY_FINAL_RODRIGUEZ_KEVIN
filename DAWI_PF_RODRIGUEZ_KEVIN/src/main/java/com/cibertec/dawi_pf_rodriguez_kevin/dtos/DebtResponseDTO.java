package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@SuperBuilder
public class DebtResponseDTO {

    private final Long id;
    private final Long conceptId;
    private final String conceptName;
    private final Long memberId;
    private final String memberName;
    private final Long stallId;
    private final String stallCode;
    private final String period;
    private final BigDecimal amount;
    private final DebtStatus status;
    private final LocalDateTime createdAt;
}
