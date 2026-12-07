package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;

import java.util.List;

public interface IDebtService {

    List<DebtResponseDTO> search(Long memberId, DebtStatus status);

    DebtResponseDTO create(DebtRequestDTO request);

    BulkDebtResponseDTO createBulk(BulkDebtRequestDTO request);
}
