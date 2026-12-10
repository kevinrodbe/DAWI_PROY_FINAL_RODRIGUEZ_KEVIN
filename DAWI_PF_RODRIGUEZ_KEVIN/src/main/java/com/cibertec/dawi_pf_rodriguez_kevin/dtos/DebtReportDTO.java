package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

@Getter
@SuperBuilder
public class DebtReportDTO {

    private final BigDecimal total;
    private final List<MemberDebtDTO> members;
}
