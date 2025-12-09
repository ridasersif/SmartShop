package com.spring.smartshop.entity;

import com.spring.smartshop.config.AppConts;
import com.spring.smartshop.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    @Column(nullable = false, unique = true)
    private String orderNumber;

    private LocalDateTime orderDate;

    private double subTotal;
    private double discountAmount;
    private double taxAmount;
    private double totalAmount;

    @ManyToOne
    @JoinColumn(name = "promo_code_id")
    private PromoCode promoCode;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private double remainingAmount;



    public void calculateTotals() {
        subTotal = 0;
        discountAmount = 0;
        totalAmount = 0;
        taxAmount = 0;

        if (orderItems != null) {
            for (OrderItem item : orderItems) {
                subTotal += item.getUnitPrice() * item.getQuantity();
            }
        }

        /*if (promoCode == null) {

            discountAmount = subTotal * AppConts.DEFAULT_PROMOCODE;
        }*/

        totalAmount = subTotal - discountAmount;
        taxAmount = totalAmount * AppConts.TVA;
        totalAmount += taxAmount;
    }
}
