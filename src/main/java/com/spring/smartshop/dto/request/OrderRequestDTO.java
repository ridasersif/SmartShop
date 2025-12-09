package com.spring.smartshop.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
    @NotNull(message = "Client ID est obligatoire")
    private Long clientId;

    @Size(min = 1, message = "Au moins un produit doit être commandé")
    private List<OrderItemDTO> items;

    private String promoCode;
}
