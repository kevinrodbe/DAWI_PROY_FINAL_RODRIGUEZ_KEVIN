package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@SuperBuilder
public class PaymentResponseDTO {

    private final Long id;
    private final String receiptNumber;
    private final Long memberId;
    private final String memberName;
    private final BigDecimal total;
    private final LocalDateTime paidAt;
    private final List<DebtResponseDTO> items;
}
