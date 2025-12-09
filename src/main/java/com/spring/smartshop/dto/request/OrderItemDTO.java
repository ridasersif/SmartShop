package com.spring.smartshop.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemDTO {
    @NotNull(message = "Product ID est obligatoire")
    private Long productId;

    @Min(value = 1, message = "Quantity doit être >= 1")
    private int quantity;
}
