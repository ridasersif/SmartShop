package com.spring.smartshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String actionType;

    private String entityName;

    private Long entityId;

    private LocalDateTime actionTime;

    @Column(length = 1000)
    private String description;
}
