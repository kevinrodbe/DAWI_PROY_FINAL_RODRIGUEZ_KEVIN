package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IStallService;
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
@RequestMapping("/api/v1/stalls")
@RequiredArgsConstructor
public class StallController {

    private final IStallService stallService;

    @GetMapping
    public ResponseEntity<List<StallResponseDTO>> findAll() {
        return ResponseEntity.ok(stallService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StallResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(stallService.findById(id));
    }

    @PostMapping
    public ResponseEntity<StallResponseDTO> create(@Valid @RequestBody StallRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stallService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StallResponseDTO> update(@PathVariable Long id,
                                                   @Valid @RequestBody StallRequestDTO request) {
        return ResponseEntity.ok(stallService.update(id, request));
    }
}
