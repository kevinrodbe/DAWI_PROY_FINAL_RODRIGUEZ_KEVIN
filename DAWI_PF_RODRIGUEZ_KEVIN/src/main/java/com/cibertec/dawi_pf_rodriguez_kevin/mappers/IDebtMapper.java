package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;

public interface IDebtMapper {

    DebtResponseDTO toResponse(DebtEntity debt);
}
