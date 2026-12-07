package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IDebtMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IDebtRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DebtService implements IDebtService {

    private final IDebtRepository debtRepository;
    private final IDebtGenerator debtGenerator;
    private final IDebtMapper debtMapper;

    @Override
    public List<DebtResponseDTO> search(Long memberId, DebtStatus status) {
        return debtRepository.search(memberId, status)
                .stream()
                .map(debtMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public DebtResponseDTO create(DebtRequestDTO request) {
        return debtMapper.toResponse(debtGenerator.generate(request));
    }

    @Override
    @Transactional
    public BulkDebtResponseDTO createBulk(BulkDebtRequestDTO request) {
        return debtGenerator.generateAll(request);
    }
}
