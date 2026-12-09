package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PaymentMapper implements IPaymentMapper {

    private final IDebtMapper debtMapper;

    @Override
    public PaymentResponseDTO toResponse(PaymentEntity payment, List<DebtEntity> items) {
        return PaymentResponseDTO.builder()
                .id(payment.getId())
                .receiptNumber("R-%06d".formatted(payment.getId()))
                .memberId(payment.getMember().getId())
                .memberName(payment.getMember().getFullName())
                .total(payment.getTotal())
                .paidAt(payment.getPaidAt())
                .items(items.stream().map(debtMapper::toResponse).toList())
                .build();
    }
}
