package com.cibertec.dawi_pf_rodriguez_kevin.mappers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.DebtEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.PaymentEntity;

import java.util.List;

public interface IPaymentMapper {

    PaymentResponseDTO toResponse(PaymentEntity payment, List<DebtEntity> items);
}
