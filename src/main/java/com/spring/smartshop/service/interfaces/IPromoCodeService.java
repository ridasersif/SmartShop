package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.PromoCodeRequestDTO;
import com.spring.smartshop.dto.response.PromoCodeResponseDTO;

import java.util.List;

public interface IPromoCodeService {

    PromoCodeResponseDTO createPromoCode(PromoCodeRequestDTO dto);

    PromoCodeResponseDTO updatePromoCode(Long id, PromoCodeRequestDTO dto);

    PromoCodeResponseDTO getPromoCodeById(Long id);

    List<PromoCodeResponseDTO> getAllPromoCodes();

    void deletePromoCode(Long id);
}
