package com.spring.smartshop.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PromoCodeRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @PositiveOrZero(message = "Discount must be >= 0")
    private double discountPercentage;

    @NotNull(message = "validFrom is required")
    private LocalDateTime validFrom;

    @NotNull(message = "validUntil is required")
    private LocalDateTime validUntil;
}
