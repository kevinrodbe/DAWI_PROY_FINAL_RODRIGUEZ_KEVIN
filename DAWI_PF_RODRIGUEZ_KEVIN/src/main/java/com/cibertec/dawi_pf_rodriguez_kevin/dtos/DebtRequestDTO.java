package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class DebtRequestDTO {

    @NotNull(message = "es obligatorio")
    private Long conceptId;

    private Long memberId;

    private Long stallId;

    @NotNull(message = "es obligatorio")
    @Pattern(regexp = "\\d{4}-(0[1-9]|1[0-2])", message = "debe tener el formato AAAA-MM")
    private String period;

    @NotNull(message = "es obligatorio")
    @Positive(message = "debe ser mayor que cero")
    @Digits(integer = 8, fraction = 2, message = "admite hasta 2 decimales")
    private BigDecimal amount;
}
