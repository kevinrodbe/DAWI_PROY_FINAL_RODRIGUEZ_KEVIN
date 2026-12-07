package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;

public interface IDebtGenerator {

    DebtEntity generate(DebtRequestDTO request);

    BulkDebtResponseDTO generateAll(BulkDebtRequestDTO request);
}
