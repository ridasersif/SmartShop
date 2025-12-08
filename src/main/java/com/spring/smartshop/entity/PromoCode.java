package com.spring.smartshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "promo_codes")
@Getter
@Setter
public class PromoCode extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    private double discountPercentage;

    private LocalDateTime validFrom;
    private LocalDateTime validUntil;

    private boolean active = true;
}
