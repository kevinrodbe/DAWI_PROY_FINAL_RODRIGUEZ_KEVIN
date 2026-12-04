package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper implements IMemberMapper {

    @Override
    public void updateEntity(MemberEntity member, MemberRequestDTO request) {
        member.setDocumentNumber(request.getDocumentNumber());
        member.setFirstName(request.getFirstName().trim());
        member.setLastName(request.getLastName().trim());
        member.setPhone(request.getPhone());
        member.setEmail(request.getEmail());
    }

    @Override
    public MemberResponseDTO toResponse(MemberEntity member) {
        return MemberResponseDTO.builder()
                .id(member.getId())
                .documentNumber(member.getDocumentNumber())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .phone(member.getPhone())
                .email(member.getEmail())
                .build();
    }
}
