package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;

import java.util.List;

public interface IStallService {

    List<StallResponseDTO> findAll();

    StallResponseDTO findById(Long id);

    StallResponseDTO create(StallRequestDTO request);

    StallResponseDTO update(Long id, StallRequestDTO request);
}
