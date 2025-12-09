package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.PaymentRequestDTO;
import com.spring.smartshop.dto.response.PaymentResponseDTO;

import java.util.List;

public interface IPaymentService {


    PaymentResponseDTO createPayment(PaymentRequestDTO dto);

    PaymentResponseDTO getPaymentById(Long id);

    List<PaymentResponseDTO> getPaymentsByOrderId(Long orderId);

    List<PaymentResponseDTO> getAllPayments();

    PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto);

    void deletePayment(Long id);
}
