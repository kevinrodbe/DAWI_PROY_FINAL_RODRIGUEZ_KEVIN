package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;

public interface IMemberMapper {

    void updateEntity(MemberEntity member, MemberRequestDTO request);

    MemberResponseDTO toResponse(MemberEntity member);
}
