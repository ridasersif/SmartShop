package com.spring.smartshop.service.impl;

import com.spring.smartshop.dto.request.PaymentRequestDTO;
import com.spring.smartshop.dto.response.PaymentResponseDTO;
import com.spring.smartshop.entity.Client;
import com.spring.smartshop.entity.Order;
import com.spring.smartshop.entity.Payment;
import com.spring.smartshop.enums.OrderStatus;
import com.spring.smartshop.enums.PaymentStatus;
import com.spring.smartshop.enums.PaymentType;
import com.spring.smartshop.exception.ResourceNotFoundException;
import com.spring.smartshop.mapper.PaymentMapper;
import com.spring.smartshop.repository.OrderRepository;
import com.spring.smartshop.repository.PaymentRepository;
import com.spring.smartshop.service.interfaces.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements IPaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentMapper paymentMapper;
    private final OrderServiceImpl orderService;


    @Override
    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {

        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));


        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Cannot add payment: order already confirmed or closed.");
        }

        if (dto.getPaymentType() == PaymentType.CHEQUE) {
            if (dto.getReference() == null || dto.getBank() == null || dto.getEncashmentDate() == null) {
                throw new RuntimeException("Cheques require reference, bank and encashment date.");
            }
            dto.setStatus(PaymentStatus.PENDING);
        }

        if (dto.getPaymentType() == PaymentType.VIREMENT) {
            if (dto.getReference() == null || dto.getBank() == null) {
                throw new RuntimeException("Virement requires reference and bank name.");
            }
        }


        if (order.getRemainingAmount() <= 0) {
            throw new IllegalArgumentException("This order is already fully paid. No further payments are allowed.");
        }


        if (dto.getAmount() > order.getRemainingAmount()) {
            throw new IllegalArgumentException(
                    "Payment amount exceeds the remaining balance. Remaining amount to pay: "
                            + order.getRemainingAmount() + " DH"
            );
        }



        Payment payment = paymentMapper.toEntity(dto);
        payment.setOrder(order);
        payment.setPaymentDate(dto.getPaymentDate() != null ? dto.getPaymentDate() : LocalDateTime.now());

        String paymentNumber = generatePaymentNumber();
        payment.setPaymentNumber(paymentNumber);


        Payment saved = paymentRepository.save(payment);


        Double totalPaid = paymentRepository.sumPaymentsByOrderId(order.getId());
        if (totalPaid == null) totalPaid = 0.0;

        Double remaining = order.getTotalAmount() - totalPaid;

        if (remaining <= 0){
            remaining = 0.0;
            order.setStatus(OrderStatus.CONFIRMED);
            orderService.updateClientStats(order.getClient(), order);
        }

        order.setRemainingAmount(remaining);
        orderRepository.save(order);

        return paymentMapper.toDTO(saved);

    }

    @Override
    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        return paymentMapper.toDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO> getPaymentsByOrderId(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));
        List<Payment> payments = paymentRepository.findByOrderId(orderId);
        return payments.stream().map(paymentMapper::toDTO).toList();
    }

    @Override
    public List<PaymentResponseDTO> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();
        return payments.stream().map(paymentMapper::toDTO).toList();
    }

    @Override
    public PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        // Update basic fields
        payment.setAmount(dto.getAmount());
        payment.setPaymentType(dto.getPaymentType());
        payment.setReference(dto.getReference());
        payment.setBank(dto.getBank());
        payment.setEncashmentDate(dto.getEncashmentDate());
        payment.setStatus(dto.getStatus());
        payment.setPaymentDate(dto.getPaymentDate() != null ? dto.getPaymentDate() : LocalDateTime.now());

        Payment updated = paymentRepository.save(payment);

        // Update remaining amount in order
        Order order = payment.getOrder();
        Double totalPaid = paymentRepository.sumPaymentsByOrderId(order.getId());
        if (totalPaid == null) totalPaid = 0.0;

        Double remaining = order.getTotalAmount() - totalPaid;
        if (remaining <= 0) {
            remaining = 0.0;
            order.setStatus(OrderStatus.CONFIRMED);
        }
        order.setRemainingAmount(remaining);
        orderRepository.save(order);

        return paymentMapper.toDTO(updated);
    }

    @Override
    public void deletePayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        Order order = payment.getOrder();

        paymentRepository.delete(payment);

        // Update remaining amount in order
        Double totalPaid = paymentRepository.sumPaymentsByOrderId(order.getId());
        if (totalPaid == null) totalPaid = 0.0;

        Double remaining = order.getTotalAmount() - totalPaid;
        if (remaining > 0 && order.getStatus() == OrderStatus.CONFIRMED) {
            order.setStatus(OrderStatus.PENDING); // Revert to pending if there is remaining amount
        }
        order.setRemainingAmount(remaining);
        orderRepository.save(order);
    }


    private String generatePaymentNumber() {
        Long count = paymentRepository.count() + 1;

        return String.format("PAY-%s-%06d",
                LocalDateTime.now().getYear(),
                count
        );
    }

}
