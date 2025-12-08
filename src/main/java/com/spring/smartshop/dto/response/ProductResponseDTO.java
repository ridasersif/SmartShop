// ProductResponseDTO.java
package com.spring.smartshop.dto.response;

import lombok.Data;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private double unitPrice;
    private int stock;
}
