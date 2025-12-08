package com.spring.smartshop.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PromoCodeResponseDTO {
    private Long id;
    private String name;
    private String code;
    private double discountPercentage;
    private LocalDateTime validFrom;
    private LocalDateTime validUntil;
}
