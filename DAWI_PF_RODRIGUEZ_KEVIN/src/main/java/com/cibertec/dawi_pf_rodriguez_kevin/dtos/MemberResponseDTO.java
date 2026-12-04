package com.cibertec.dawi_pf_rodriguez_kevin.dtos;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class MemberResponseDTO {

    private final Long id;
    private final String documentNumber;
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String email;
}
