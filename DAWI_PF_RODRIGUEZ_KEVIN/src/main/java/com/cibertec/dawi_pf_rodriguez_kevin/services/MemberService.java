package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IMemberMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService implements IMemberService {

    private final IMemberRepository memberRepository;
    private final IMemberMapper memberMapper;

    @Override
    public List<MemberResponseDTO> findAll() {
        return memberRepository.findAllByOrderByLastNameAscFirstNameAsc()
                .stream()
                .map(memberMapper::toResponse)
                .toList();
    }

    @Override
    public MemberResponseDTO findById(Long id) {
        return memberMapper.toResponse(getOrThrow(id));
    }

    @Override
    @Transactional
    public MemberResponseDTO create(MemberRequestDTO request) {
        if (memberRepository.existsByDocumentNumber(request.getDocumentNumber())) {
            throw duplicatedDocument(request);
        }
        return save(MemberEntity.builder().build(), request);
    }

    @Override
    @Transactional
    public MemberResponseDTO update(Long id, MemberRequestDTO request) {
        MemberEntity member = getOrThrow(id);
        if (memberRepository.existsByDocumentNumberAndIdNot(request.getDocumentNumber(), id)) {
            throw duplicatedDocument(request);
        }
        return save(member, request);
    }

    private MemberResponseDTO save(MemberEntity member, MemberRequestDTO request) {
        memberMapper.updateEntity(member, request);
        return memberMapper.toResponse(memberRepository.save(member));
    }

    private MemberEntity getOrThrow(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el socio " + id));
    }

    private ConflictException duplicatedDocument(MemberRequestDTO request) {
        return new ConflictException("Ya existe un socio con el documento " + request.getDocumentNumber());
    }
}
