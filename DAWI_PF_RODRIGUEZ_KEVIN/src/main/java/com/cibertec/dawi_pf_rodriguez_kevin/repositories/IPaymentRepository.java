package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface IPaymentRepository extends JpaRepository<PaymentEntity, Long> {

    @Query("""
            select payment from PaymentEntity payment
            join fetch payment.member
            where payment.paidAt >= :start and payment.paidAt < :end
            order by payment.paidAt, payment.id
            """)
    List<PaymentEntity> findPaidBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
