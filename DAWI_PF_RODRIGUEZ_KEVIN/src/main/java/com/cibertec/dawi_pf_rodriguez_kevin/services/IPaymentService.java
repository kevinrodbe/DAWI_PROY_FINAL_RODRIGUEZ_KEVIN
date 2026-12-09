package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.PaymentResponseDTO;

public interface IPaymentService {

    PaymentResponseDTO pay(PaymentRequestDTO request);

    PaymentResponseDTO findById(Long id);
}
