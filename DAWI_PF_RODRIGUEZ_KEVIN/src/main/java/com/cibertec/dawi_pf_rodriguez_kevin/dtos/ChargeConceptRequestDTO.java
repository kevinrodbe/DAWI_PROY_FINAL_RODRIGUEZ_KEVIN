package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class ChargeConceptRequestDTO {

    @NotBlank(message = "es obligatorio")
    @Size(max = 80, message = "admite hasta 80 caracteres")
    private String name;

    @Size(max = 200, message = "admite hasta 200 caracteres")
    private String description;
}
