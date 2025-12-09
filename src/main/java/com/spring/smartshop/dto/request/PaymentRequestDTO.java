package com.spring.smartshop.dto.request;

import com.spring.smartshop.enums.PaymentStatus;
import com.spring.smartshop.enums.PaymentType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    @NotNull(message = "L'ID de la commande est obligatoire.")
    private Long orderId;

    @NotNull(message = "Le montant est obligatoire.")
    @Positive(message = "Le montant doit être positif.")
    private Double   amount;

    @NotNull(message = "Le statut du paiement est obligatoire.")
    private PaymentStatus status;

    @NotNull(message = "Le type de paiement est obligatoire.")
    private PaymentType paymentType;

    private LocalDateTime paymentDate;

    private LocalDateTime encashmentDate;

    @Size(max = 255, message = "La référence ne doit pas dépasser 255 caractères.")
    private String reference;

    @Size(max = 255, message = "Le nom de la banque ne doit pas dépasser 255 caractères.")
    private String bank;
}
