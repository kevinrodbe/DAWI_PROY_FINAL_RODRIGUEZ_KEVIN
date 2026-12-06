package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import org.springframework.stereotype.Component;

@Component
public class StallMapper implements IStallMapper {

    private static final String ASSOCIATION_NAME = "Asociación";

    @Override
    public void updateEntity(StallEntity stall, StallRequestDTO request, MemberEntity member) {
        stall.setCode(request.getCode().trim().toUpperCase());
        stall.setDescription(request.getDescription());
        stall.setMember(member);
    }

    @Override
    public StallResponseDTO toResponse(StallEntity stall) {
        MemberEntity member = stall.getMember();
        return StallResponseDTO.builder()
                .id(stall.getId())
                .code(stall.getCode())
                .description(stall.getDescription())
                .memberId(member == null ? null : member.getId())
                .ownerType(stall.getOwnerType())
                .ownerName(member == null ? ASSOCIATION_NAME : member.getFullName())
                .build();
    }
}
