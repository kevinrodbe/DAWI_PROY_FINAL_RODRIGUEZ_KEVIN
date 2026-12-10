package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@SuperBuilder
public class DailyCashReportDTO {

    private final LocalDate date;
    private final BigDecimal total;
    private final List<ConceptTotalDTO> totalsByConcept;
    private final List<PaymentResponseDTO> payments;
}
