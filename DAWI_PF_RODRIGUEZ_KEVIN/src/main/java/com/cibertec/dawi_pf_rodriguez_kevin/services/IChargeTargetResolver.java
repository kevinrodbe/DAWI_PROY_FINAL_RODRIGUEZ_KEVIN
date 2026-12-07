package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;

import java.util.List;

public interface IChargeTargetResolver {

    ChargeTarget resolve(DebtRequestDTO request);

    List<ChargeTarget> resolveAll(BulkDebtRequestDTO request);
}
