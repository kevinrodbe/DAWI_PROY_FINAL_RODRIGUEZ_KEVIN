package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DailyCashReportDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtReportDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.services.ICashReportService;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IDebtReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ICashReportService cashReportService;
    private final IDebtReportService debtReportService;

    @GetMapping("/daily-cash")
    public ResponseEntity<DailyCashReportDTO> dailyCash(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(cashReportService.dailyCash(Optional.ofNullable(date).orElseGet(LocalDate::now)));
    }

    @GetMapping("/debts-by-member")
    public ResponseEntity<DebtReportDTO> debtsByMember(@RequestParam(required = false) Long memberId) {
        return ResponseEntity.ok(debtReportService.debtsByMember(memberId));
    }
}
