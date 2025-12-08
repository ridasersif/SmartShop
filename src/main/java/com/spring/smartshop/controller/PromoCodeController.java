package com.spring.smartshop.controller;

import com.spring.smartshop.dto.request.PromoCodeRequestDTO;
import com.spring.smartshop.dto.response.PromoCodeResponseDTO;
import com.spring.smartshop.security.UserContext;
import com.spring.smartshop.service.interfaces.IPromoCodeService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/promocodes")
@RequiredArgsConstructor
public class PromoCodeController {

    private final IPromoCodeService promoCodeService;
    private final UserContext userContext;

    @PostMapping
    public PromoCodeResponseDTO createPromoCode(@RequestBody PromoCodeRequestDTO dto, HttpSession session) {
        userContext.checkAdmin(session);
        return promoCodeService.createPromoCode(dto);
    }

    @GetMapping("/{id}")
    public PromoCodeResponseDTO getPromoCode(@PathVariable Long id) {
        return promoCodeService.getPromoCodeById(id);
    }

    @GetMapping
    public List<PromoCodeResponseDTO> getAllPromoCodes() {
        return promoCodeService.getAllPromoCodes();
    }

    @PutMapping("/{id}")
    public PromoCodeResponseDTO updatePromoCode(@PathVariable Long id, @RequestBody PromoCodeRequestDTO dto, HttpSession session) {
        userContext.checkAdmin(session);
        return promoCodeService.updatePromoCode(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePromoCode(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        promoCodeService.deletePromoCode(id);
    }
}
