// ProductRequestDTO.java
package com.spring.smartshop.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequestDTO {
    @NotBlank(message = "Le nom du produit est obligatoire")
    private String name;

    @Min(value = 0, message = "Le prix doit être >= 0")
    private double unitPrice;

    @Min(value = 0, message = "Le stock doit être >= 0")
    private int stock;
}
