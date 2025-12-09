package com.spring.smartshop.repository;

import com.spring.smartshop.entity.PromoCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PromoCodeRepository extends JpaRepository<PromoCode,Long> {
    Optional<PromoCode> findPromoCodeByCode(String code);
    Optional<PromoCode> findByCode(String code);
    boolean existsByName(String name);
}
