package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IDebtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/debts")
@RequiredArgsConstructor
public class DebtController {

    private final IDebtService debtService;

    @GetMapping
    public ResponseEntity<List<DebtResponseDTO>> search(@RequestParam(required = false) Long memberId,
                                                        @RequestParam(required = false) DebtStatus status) {
        return ResponseEntity.ok(debtService.search(memberId, status));
    }

    @PostMapping
    public ResponseEntity<DebtResponseDTO> create(@Valid @RequestBody DebtRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(debtService.create(request));
    }

    @PostMapping("/bulk")
    public ResponseEntity<BulkDebtResponseDTO> createBulk(@Valid @RequestBody BulkDebtRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(debtService.createBulk(request));
    }
}
