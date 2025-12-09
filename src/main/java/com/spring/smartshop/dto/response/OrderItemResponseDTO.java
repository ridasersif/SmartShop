package com.spring.smartshop.dto.response;

import lombok.Data;

@Data
public class OrderItemResponseDTO {
    private Long productId;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double total;
}
