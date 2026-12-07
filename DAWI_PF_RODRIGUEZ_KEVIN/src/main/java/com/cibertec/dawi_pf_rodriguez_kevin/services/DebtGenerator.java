package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkDebtResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.BulkTarget;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DebtRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IChargeConceptRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IDebtRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DebtGenerator implements IDebtGenerator {

    private final IDebtRepository debtRepository;
    private final IChargeConceptRepository conceptRepository;
    private final IChargeTargetResolver targetResolver;

    @Override
    public DebtEntity generate(DebtRequestDTO request) {
        ChargeConceptEntity concept = findConcept(request.getConceptId());
        ChargeTarget target = targetResolver.resolve(request);
        String chargeKey = target.chargeKey(concept.getId(), request.getPeriod());
        if (debtRepository.findChargeKeys(concept.getId(), request.getPeriod()).contains(chargeKey)) {
            throw new ConflictException("Ese cargo ya fue generado para el periodo " + request.getPeriod());
        }
        DebtEntity debt = pendingDebt(concept, target, request.getPeriod());
        debt.setAmount(toMoney(request.getAmount()));
        return debtRepository.save(debt);
    }

    @Override
    public BulkDebtResponseDTO generateAll(BulkDebtRequestDTO request) {
        ChargeConceptEntity concept = findConcept(request.getConceptId());
        Set<String> existingKeys = debtRepository.findChargeKeys(concept.getId(), request.getPeriod());
        List<ChargeTarget> targets = targetResolver.resolveAll(request);
        List<DebtEntity> debts = targets.stream()
                .filter(target -> !existingKeys.contains(target.chargeKey(concept.getId(), request.getPeriod())))
                .map(target -> {
                    DebtEntity debt = pendingDebt(concept, target, request.getPeriod());
                    debt.setAmount(toMoney(request.getAmount()));
                    return debt;
                })
                .toList();
        debtRepository.saveAll(debts);
        return BulkDebtResponseDTO.builder()
                .created(debts.size())
                .skipped(requestedCount(request, targets) - debts.size())
                .build();
    }

    private int requestedCount(BulkDebtRequestDTO request, List<ChargeTarget> targets) {
        if (request.getTarget() == BulkTarget.SELECTED_STALLS) {
            return (int) request.getStallIds().stream().distinct().count();
        }
        return targets.size();
    }

    private ChargeConceptEntity findConcept(Long conceptId) {
        return conceptRepository.findById(conceptId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el motivo de cobro " + conceptId));
    }

    private DebtEntity pendingDebt(ChargeConceptEntity concept, ChargeTarget target, String period) {
        return DebtEntity.builder()
                .concept(concept)
                .member(target.member())
                .stall(target.stall())
                .period(period)
                .status(DebtStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .chargeKey(target.chargeKey(concept.getId(), period))
                .build();
    }

    private BigDecimal toMoney(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
