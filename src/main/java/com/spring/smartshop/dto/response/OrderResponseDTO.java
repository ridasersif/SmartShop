package com.spring.smartshop.dto.response;

import com.spring.smartshop.enums.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Long orderId;
    private String orderNumber;
    private LocalDateTime orderDate;
    private Long clientId;
    private String clientName;
    private List<OrderItemResponseDTO> items;
    private double subTotal;
    private double discountAmount;
    private double taxAmount;
    private double totalAmount;
    private String promoCode;
    private OrderStatus status;
    private double remainingAmount;
}
