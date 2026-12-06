package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IStallMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IStallRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StallService implements IStallService {

    private final IStallRepository stallRepository;
    private final IMemberRepository memberRepository;
    private final IStallMapper stallMapper;

    @Override
    public List<StallResponseDTO> findAll() {
        return stallRepository.findAllByOrderByCodeAsc()
                .stream()
                .map(stallMapper::toResponse)
                .toList();
    }

    @Override
    public StallResponseDTO findById(Long id) {
        return stallMapper.toResponse(getOrThrow(id));
    }

    @Override
    @Transactional
    public StallResponseDTO create(StallRequestDTO request) {
        if (stallRepository.existsByCode(normalizedCode(request))) {
            throw duplicatedCode(request);
        }
        return save(StallEntity.builder().build(), request);
    }

    @Override
    @Transactional
    public StallResponseDTO update(Long id, StallRequestDTO request) {
        StallEntity stall = getOrThrow(id);
        if (stallRepository.existsByCodeAndIdNot(normalizedCode(request), id)) {
            throw duplicatedCode(request);
        }
        return save(stall, request);
    }

    private StallResponseDTO save(StallEntity stall, StallRequestDTO request) {
        stallMapper.updateEntity(stall, request, findOwner(request.getMemberId()));
        return stallMapper.toResponse(stallRepository.save(stall));
    }

    private MemberEntity findOwner(Long memberId) {
        if (memberId == null) {
            return null;
        }
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el socio " + memberId));
    }

    private StallEntity getOrThrow(Long id) {
        return stallRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el puesto " + id));
    }

    private String normalizedCode(StallRequestDTO request) {
        return request.getCode().trim().toUpperCase();
    }

    private ConflictException duplicatedCode(StallRequestDTO request) {
        return new ConflictException("Ya existe un puesto con el código " + normalizedCode(request));
    }
}
