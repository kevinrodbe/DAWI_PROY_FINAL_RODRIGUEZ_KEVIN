package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.BusinessRuleException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IStallRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ChargeTargetResolver implements IChargeTargetResolver {

    private final IMemberRepository memberRepository;
    private final IStallRepository stallRepository;

    @Override
    public ChargeTarget resolve(DebtRequestDTO request) {
        if (request.getStallId() != null) {
            return resolveStall(request);
        }
        if (request.getMemberId() == null) {
            throw new BusinessRuleException("Debes indicar un socio o un puesto");
        }
        MemberEntity member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("No existe el socio " + request.getMemberId()));
        return ChargeTarget.builder().member(member).build();
    }

    @Override
    public List<ChargeTarget> resolveAll(BulkDebtRequestDTO request) {
        return switch (request.getTarget()) {
            case ALL_MEMBERS -> memberRepository.findAll()
                    .stream()
                    .map(member -> ChargeTarget.builder().member(member).build())
                    .toList();
            case ALL_MEMBER_STALLS -> toTargets(stallRepository.findByMemberIsNotNullOrderByCodeAsc());
            case SELECTED_STALLS -> toTargets(findSelectedStalls(request.getStallIds()));
        };
    }

    private ChargeTarget resolveStall(DebtRequestDTO request) {
        StallEntity stall = stallRepository.findById(request.getStallId())
                .orElseThrow(() -> new ResourceNotFoundException("No existe el puesto " + request.getStallId()));
        MemberEntity owner = stall.getMember();
        if (owner == null) {
            throw new BusinessRuleException("Los puestos de la asociación no generan deuda");
        }
        if (request.getMemberId() != null && !request.getMemberId().equals(owner.getId())) {
            throw new BusinessRuleException("El puesto no pertenece al socio indicado");
        }
        return ChargeTarget.builder().member(owner).stall(stall).build();
    }

    private List<StallEntity> findSelectedStalls(List<Long> stallIds) {
        if (stallIds == null || stallIds.isEmpty()) {
            throw new BusinessRuleException("Debes seleccionar al menos un puesto");
        }
        List<StallEntity> stalls = stallRepository.findAllById(stallIds);
        if (stalls.size() != new HashSet<>(stallIds).size()) {
            throw new ResourceNotFoundException("Alguno de los puestos seleccionados no existe");
        }
        return stalls;
    }

    private List<ChargeTarget> toTargets(List<StallEntity> stalls) {
        return stalls.stream()
                .filter(stall -> stall.getMember() != null)
                .map(stall -> ChargeTarget.builder().member(stall.getMember()).stall(stall).build())
                .toList();
    }
}
