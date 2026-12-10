package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.test.annotation.DirtiesContext;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext
class DebtLockingTest {

    @Test
    void rejectsASecondPaymentOfTheSameItem(ApplicationContext context) {
        IDebtRepository debtRepository = context.getBean(IDebtRepository.class);
        MemberEntity member = context.getBean(IMemberRepository.class).save(MemberEntity.builder()
                .documentNumber("99999999")
                .firstName("Ana")
                .lastName("Lopez")
                .build());
        ChargeConceptEntity concept = context.getBean(IChargeConceptRepository.class)
                .save(ChargeConceptEntity.builder().name("Agua").build());
        Long debtId = debtRepository.save(DebtEntity.builder()
                .member(member)
                .concept(concept)
                .period("2026-12")
                .amount(BigDecimal.TEN)
                .status(DebtStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .chargeKey("locking-test")
                .build()).getId();
        DebtEntity firstRead = debtRepository.findById(debtId).orElseThrow();
        DebtEntity secondRead = debtRepository.findById(debtId).orElseThrow();

        firstRead.setStatus(DebtStatus.PAID);
        debtRepository.save(firstRead);
        secondRead.setStatus(DebtStatus.PAID);

        assertThrows(OptimisticLockingFailureException.class, () -> debtRepository.save(secondRead));
    }
}
