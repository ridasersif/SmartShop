package com.spring.smartshop.controller;

import com.spring.smartshop.dto.request.PaymentRequestDTO;
import com.spring.smartshop.dto.response.PaymentResponseDTO;
import com.spring.smartshop.security.SessionManager;
import com.spring.smartshop.security.UserContext;
import com.spring.smartshop.service.interfaces.IPaymentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final IPaymentService paymentService;
    private final SessionManager sessionManager;
    private final UserContext userContext;


    @PostMapping
    public PaymentResponseDTO createPayment(@RequestBody PaymentRequestDTO dto,
                                            HttpSession session) {
        userContext.checkAdmin(session);
        return paymentService.createPayment(dto);
    }


    @GetMapping("/{id}")
    public PaymentResponseDTO getPayment(@PathVariable Long id,
                                         HttpSession session) {
        userContext.checkAdmin(session);
        return paymentService.getPaymentById(id);
    }


    @GetMapping("/order/{orderId}")
    public List<PaymentResponseDTO> getPaymentsByOrder(@PathVariable Long orderId,
                                                       HttpSession session) {
        userContext.checkAdmin(session);
        return paymentService.getPaymentsByOrderId(orderId);
    }


    @GetMapping
    public List<PaymentResponseDTO> getAllPayments(HttpSession session) {
        userContext.checkAdmin(session);
        return paymentService.getAllPayments();
    }


    @PutMapping("/{id}")
    public PaymentResponseDTO updatePayment(@PathVariable Long id,
                                            @RequestBody PaymentRequestDTO dto,
                                            HttpSession session) {
        userContext.checkAdmin(session);
        return paymentService.updatePayment(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        paymentService.deletePayment(id);
    }
}
