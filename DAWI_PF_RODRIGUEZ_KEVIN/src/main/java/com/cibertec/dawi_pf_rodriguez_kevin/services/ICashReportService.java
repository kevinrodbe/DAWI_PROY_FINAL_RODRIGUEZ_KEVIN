package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DailyCashReportDTO;

import java.time.LocalDate;

public interface ICashReportService {

    DailyCashReportDTO dailyCash(LocalDate date);
}
