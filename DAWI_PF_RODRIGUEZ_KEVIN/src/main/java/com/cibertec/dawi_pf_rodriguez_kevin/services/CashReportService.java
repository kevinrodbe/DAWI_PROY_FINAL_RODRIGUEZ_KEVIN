package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ConceptTotalDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.DailyCashReportDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.IPaymentMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IDebtRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CashReportService implements ICashReportService {

    private final IPaymentRepository paymentRepository;
    private final IDebtRepository debtRepository;
    private final IPaymentMapper paymentMapper;

    @Override
    public DailyCashReportDTO dailyCash(LocalDate date) {
        List<PaymentEntity> payments = paymentRepository.findPaidBetween(
                date.atStartOfDay(), date.plusDays(1).atStartOfDay());
        List<DebtEntity> items = debtRepository.findByPayments(payments.stream().map(PaymentEntity::getId).toList());
        Map<Long, List<DebtEntity>> itemsByPayment = items.stream()
                .collect(Collectors.groupingBy(item -> item.getPayment().getId()));
        return DailyCashReportDTO.builder()
                .date(date)
                .total(payments.stream().map(PaymentEntity::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add))
                .totalsByConcept(totalsByConcept(items))
                .payments(payments.stream()
                        .map(payment -> paymentMapper.toResponse(payment,
                                itemsByPayment.getOrDefault(payment.getId(), List.of())))
                        .toList())
                .build();
    }

    private List<ConceptTotalDTO> totalsByConcept(List<DebtEntity> items) {
        return items.stream()
                .collect(Collectors.toMap(item -> item.getConcept().getName(), DebtEntity::getAmount,
                        BigDecimal::add, TreeMap::new))
                .entrySet()
                .stream()
                .<ConceptTotalDTO>map(entry -> ConceptTotalDTO.builder()
                        .conceptName(entry.getKey())
                        .total(entry.getValue())
                        .build())
                .toList();
    }
}
