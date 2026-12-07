package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IChargeConceptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/charge-concepts")
@RequiredArgsConstructor
public class ChargeConceptController {

    private final IChargeConceptService conceptService;

    @GetMapping
    public ResponseEntity<List<ChargeConceptResponseDTO>> findAll() {
        return ResponseEntity.ok(conceptService.findAll());
    }

    @PostMapping
    public ResponseEntity<ChargeConceptResponseDTO> create(@Valid @RequestBody ChargeConceptRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(conceptService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChargeConceptResponseDTO> update(@PathVariable Long id,
                                                           @Valid @RequestBody ChargeConceptRequestDTO request) {
        return ResponseEntity.ok(conceptService.update(id, request));
    }
}
