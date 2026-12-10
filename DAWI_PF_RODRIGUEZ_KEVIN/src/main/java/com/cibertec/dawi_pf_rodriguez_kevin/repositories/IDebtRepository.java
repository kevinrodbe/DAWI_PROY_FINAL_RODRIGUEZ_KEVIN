package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface IDebtRepository extends JpaRepository<DebtEntity, Long> {

    @Query("""
            select debt from DebtEntity debt
            join fetch debt.concept
            join fetch debt.member
            left join fetch debt.stall
            where (:memberId is null or debt.member.id = :memberId)
            and (:status is null or debt.status = :status)
            order by debt.createdAt desc, debt.id desc
            """)
    List<DebtEntity> search(@Param("memberId") Long memberId, @Param("status") DebtStatus status);

    @Query("""
            select debt from DebtEntity debt
            join fetch debt.concept
            join fetch debt.member
            left join fetch debt.stall
            where debt.payment.id = :paymentId
            order by debt.id
            """)
    List<DebtEntity> findByPayment(@Param("paymentId") Long paymentId);

    @Query("""
            select debt from DebtEntity debt
            join fetch debt.concept
            join fetch debt.member
            left join fetch debt.stall
            where debt.payment.id in :paymentIds
            order by debt.id
            """)
    List<DebtEntity> findByPayments(@Param("paymentIds") Collection<Long> paymentIds);

    @Query("""
            select debt.chargeKey from DebtEntity debt
            where debt.concept.id = :conceptId and debt.period = :period
            """)
    Set<String> findChargeKeys(@Param("conceptId") Long conceptId, @Param("period") String period);
}
