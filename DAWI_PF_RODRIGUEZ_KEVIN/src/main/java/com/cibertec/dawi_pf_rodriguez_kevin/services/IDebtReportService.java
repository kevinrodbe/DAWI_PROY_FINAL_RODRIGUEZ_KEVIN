package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtReportDTO;

public interface IDebtReportService {

    DebtReportDTO debtsByMember(Long memberId);
}
