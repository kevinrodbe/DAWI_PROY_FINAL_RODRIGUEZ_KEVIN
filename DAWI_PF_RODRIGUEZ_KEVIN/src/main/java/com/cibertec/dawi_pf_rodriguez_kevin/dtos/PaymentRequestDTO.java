package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class PaymentRequestDTO {

    @NotNull(message = "es obligatorio")
    private Long memberId;

    @NotEmpty(message = "debe incluir al menos un ítem")
    private Set<@NotNull Long> debtIds;
}
