package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import org.springframework.stereotype.Component;

@Component
public class DebtMapper implements IDebtMapper {

    @Override
    public DebtResponseDTO toResponse(DebtEntity debt) {
        StallEntity stall = debt.getStall();
        return DebtResponseDTO.builder()
                .id(debt.getId())
                .conceptId(debt.getConcept().getId())
                .conceptName(debt.getConcept().getName())
                .memberId(debt.getMember().getId())
                .memberName(debt.getMember().getFullName())
                .stallId(stall == null ? null : stall.getId())
                .stallCode(stall == null ? null : stall.getCode())
                .period(debt.getPeriod())
                .amount(debt.getAmount())
                .status(debt.getStatus())
                .createdAt(debt.getCreatedAt())
                .build();
    }
}
