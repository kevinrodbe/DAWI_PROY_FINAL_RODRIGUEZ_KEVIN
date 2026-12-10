package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtReportDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberDebtDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IDebtMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IDebtRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DebtReportService implements IDebtReportService {

    private final IDebtRepository debtRepository;
    private final IMemberRepository memberRepository;
    private final IDebtMapper debtMapper;

    @Override
    public DebtReportDTO debtsByMember(Long memberId) {
        if (memberId != null && !memberRepository.existsById(memberId)) {
            throw new ResourceNotFoundException("No existe el socio " + memberId);
        }
        List<MemberDebtDTO> members = debtRepository.search(memberId, DebtStatus.PENDING)
                .stream()
                .sorted(Comparator.comparing((DebtEntity debt) -> debt.getMember().getFullName())
                        .thenComparing(DebtEntity::getPeriod)
                        .thenComparing(DebtEntity::getId))
                .collect(Collectors.groupingBy(DebtEntity::getMember, LinkedHashMap::new, Collectors.toList()))
                .entrySet()
                .stream()
                .map(entry -> toMemberDebt(entry.getKey(), entry.getValue()))
                .toList();
        return DebtReportDTO.builder()
                .total(members.stream().map(MemberDebtDTO::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add))
                .members(members)
                .build();
    }

    private MemberDebtDTO toMemberDebt(MemberEntity member, List<DebtEntity> debts) {
        return MemberDebtDTO.builder()
                .memberId(member.getId())
                .memberName(member.getFullName())
                .total(debts.stream().map(DebtEntity::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add))
                .items(debts.stream().map(debtMapper::toResponse).toList())
                .build();
    }
}
