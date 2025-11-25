package com.spring.smartshop.entity;

import com.spring.smartshop.enums.PaymentStatus;
import com.spring.smartshop.enums.PaymentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
public class Payment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "payment_number")
    private Integer paymentNumber; // 1,2,3...

    @Column(name = "amount", precision = 19, scale = 2)
    private BigDecimal amount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_Type", length = 20)
    private PaymentType paymentType;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "encashment_date")
    private LocalDateTime encashmentDate; // date when actual cash/booked

    private String reference; // receipt number, cheque number, transfer reference
    private String bank;
}
