package com.spring.smartshop.entity;

import com.spring.smartshop.enums.CustomerTier;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clients")
@Data
public class Client extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    private CustomerTier tier;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}

