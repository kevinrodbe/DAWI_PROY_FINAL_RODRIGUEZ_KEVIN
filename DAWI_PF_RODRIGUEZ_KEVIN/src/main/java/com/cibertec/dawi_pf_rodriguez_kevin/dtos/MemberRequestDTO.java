package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class MemberRequestDTO {

    @NotBlank(message = "es obligatorio")
    @Pattern(regexp = "\\d{8,11}", message = "debe tener entre 8 y 11 dígitos")
    private String documentNumber;

    @NotBlank(message = "es obligatorio")
    @Size(max = 100, message = "admite hasta 100 caracteres")
    private String firstName;

    @NotBlank(message = "es obligatorio")
    @Size(max = 100, message = "admite hasta 100 caracteres")
    private String lastName;

    @Size(max = 15, message = "admite hasta 15 caracteres")
    private String phone;

    @Email(message = "no es un correo válido")
    @Size(max = 150, message = "admite hasta 150 caracteres")
    private String email;
}
