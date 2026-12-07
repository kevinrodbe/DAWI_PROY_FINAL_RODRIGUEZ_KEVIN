package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IChargeConceptMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IChargeConceptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChargeConceptService implements IChargeConceptService {

    private final IChargeConceptRepository conceptRepository;
    private final IChargeConceptMapper conceptMapper;

    @Override
    public List<ChargeConceptResponseDTO> findAll() {
        return conceptRepository.findAllByOrderByNameAsc()
                .stream()
                .map(conceptMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ChargeConceptResponseDTO create(ChargeConceptRequestDTO request) {
        if (conceptRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw duplicatedName(request);
        }
        return save(ChargeConceptEntity.builder().build(), request);
    }

    @Override
    @Transactional
    public ChargeConceptResponseDTO update(Long id, ChargeConceptRequestDTO request) {
        ChargeConceptEntity concept = conceptRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el motivo de cobro " + id));
        if (conceptRepository.existsByNameIgnoreCaseAndIdNot(request.getName().trim(), id)) {
            throw duplicatedName(request);
        }
        return save(concept, request);
    }

    private ChargeConceptResponseDTO save(ChargeConceptEntity concept, ChargeConceptRequestDTO request) {
        conceptMapper.updateEntity(concept, request);
        return conceptMapper.toResponse(conceptRepository.save(concept));
    }

    private ConflictException duplicatedName(ChargeConceptRequestDTO request) {
        return new ConflictException("Ya existe el motivo de cobro " + request.getName().trim());
    }
}
