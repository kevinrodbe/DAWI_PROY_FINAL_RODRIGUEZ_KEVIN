package com.cibertec.dawi_pf_rodriguez_kevin.repositories;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPaymentRepository extends JpaRepository<PaymentEntity, Long> {
}
