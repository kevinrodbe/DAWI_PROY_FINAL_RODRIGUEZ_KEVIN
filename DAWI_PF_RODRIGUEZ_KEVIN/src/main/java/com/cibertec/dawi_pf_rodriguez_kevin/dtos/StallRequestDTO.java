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
public class StallRequestDTO {

    @NotBlank(message = "es obligatorio")
    @Size(max = 20, message = "admite hasta 20 caracteres")
    private String code;

    @Size(max = 150, message = "admite hasta 150 caracteres")
    private String description;

    private Long memberId;
}
