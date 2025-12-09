package com.spring.smartshop.dto.response;

import com.spring.smartshop.enums.PaymentStatus;
import com.spring.smartshop.enums.PaymentType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO {

    private Long id;
    private Long orderId;

    private String paymentNumber;
    private Double  amount;

    private PaymentStatus status;
    private PaymentType paymentType;

    private LocalDateTime paymentDate;
    private LocalDateTime encashmentDate;

    private String reference;
    private String bank;
}
