package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.BusinessRuleException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IPaymentMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IDebtRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService implements IPaymentService {

    private final IPaymentRepository paymentRepository;
    private final IDebtRepository debtRepository;
    private final IPaymentMapper paymentMapper;

    @Override
    @Transactional
    public PaymentResponseDTO pay(PaymentRequestDTO request) {
        List<DebtEntity> debts = findPayableDebts(request);
        PaymentEntity payment = paymentRepository.save(PaymentEntity.builder()
                .member(debts.getFirst().getMember())
                .total(debts.stream().map(DebtEntity::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add))
                .paidAt(LocalDateTime.now())
                .build());
        debts.forEach(debt -> {
            debt.setStatus(DebtStatus.PAID);
            debt.setPayment(payment);
        });
        return paymentMapper.toResponse(payment, debts);
    }

    @Override
    public PaymentResponseDTO findById(Long id) {
        PaymentEntity payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el pago " + id));
        return paymentMapper.toResponse(payment, debtRepository.findByPayment(id));
    }

    private List<DebtEntity> findPayableDebts(PaymentRequestDTO request) {
        List<DebtEntity> debts = debtRepository.findAllById(request.getDebtIds());
        if (debts.size() != request.getDebtIds().size()) {
            throw new ResourceNotFoundException("Alguno de los ítems no existe");
        }
        if (debts.stream().anyMatch(debt -> !debt.getMember().getId().equals(request.getMemberId()))) {
            throw new BusinessRuleException("Todos los ítems deben pertenecer al socio indicado");
        }
        if (debts.stream().anyMatch(debt -> debt.getStatus() != DebtStatus.PENDING)) {
            throw new ConflictException("Alguno de los ítems ya fue pagado");
        }
        return debts;
    }
}
