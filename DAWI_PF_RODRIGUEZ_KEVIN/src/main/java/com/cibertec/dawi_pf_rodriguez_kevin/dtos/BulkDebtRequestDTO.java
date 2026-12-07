package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class BulkDebtRequestDTO {

    @NotNull(message = "es obligatorio")
    private Long conceptId;

    @NotNull(message = "es obligatorio")
    @Pattern(regexp = "\\d{4}-(0[1-9]|1[0-2])", message = "debe tener el formato AAAA-MM")
    private String period;

    @NotNull(message = "es obligatorio")
    @Positive(message = "debe ser mayor que cero")
    @Digits(integer = 8, fraction = 2, message = "admite hasta 2 decimales")
    private BigDecimal amount;

    @NotNull(message = "es obligatorio")
    private BulkTarget target;

    @Builder.Default
    private List<Long> stallIds = new ArrayList<>();
}
