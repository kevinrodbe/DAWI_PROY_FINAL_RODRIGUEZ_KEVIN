package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberResponseDTO;

import java.util.List;

public interface IMemberService {

    List<MemberResponseDTO> findAll();

    MemberResponseDTO findById(Long id);

    MemberResponseDTO create(MemberRequestDTO request);

    MemberResponseDTO update(Long id, MemberRequestDTO request);
}
