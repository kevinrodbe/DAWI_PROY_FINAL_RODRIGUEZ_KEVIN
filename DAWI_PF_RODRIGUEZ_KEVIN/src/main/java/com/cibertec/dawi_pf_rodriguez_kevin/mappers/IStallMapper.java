package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;

public interface IStallMapper {

    void updateEntity(StallEntity stall, StallRequestDTO request, MemberEntity member);

    StallResponseDTO toResponse(StallEntity stall);
}
