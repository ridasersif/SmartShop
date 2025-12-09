package com.spring.smartshop.service.impl;

import com.spring.smartshop.dto.request.PromoCodeRequestDTO;
import com.spring.smartshop.dto.response.PromoCodeResponseDTO;
import com.spring.smartshop.entity.PromoCode;
import com.spring.smartshop.exception.ResourceNotFoundException;
import com.spring.smartshop.mapper.PromoCodeMapper;
import com.spring.smartshop.repository.PromoCodeRepository;
import com.spring.smartshop.service.interfaces.IPromoCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromoCodeServiceImpl implements IPromoCodeService {

    private final PromoCodeRepository promoCodeRepository;
    private final PromoCodeMapper promoCodeMapper;

    @Override
    @Transactional
    public PromoCodeResponseDTO createPromoCode(PromoCodeRequestDTO dto) {

        if(promoCodeRepository.existsByName(dto.getName())){
            throw new IllegalArgumentException("Ce promo code "+dto.getName()+" existe déjà !");
        }

        PromoCode promoCode = promoCodeMapper.toEntity(dto);

        promoCode.setCode(generatePromoCode());

        promoCodeRepository.save(promoCode);
        return promoCodeMapper.toResponse(promoCode);
    }

    @Override
    @Transactional
    public PromoCodeResponseDTO updatePromoCode(Long id, PromoCodeRequestDTO dto) {
        PromoCode promoCode = promoCodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PromoCode not found with id: " + id));

        promoCode.setName(dto.getName());
        promoCode.setDiscountPercentage(dto.getDiscountPercentage());
        promoCode.setValidFrom(dto.getValidFrom());
        promoCode.setValidUntil(dto.getValidUntil());

        promoCodeRepository.save(promoCode);
        return promoCodeMapper.toResponse(promoCode);
    }

    @Override
    public PromoCodeResponseDTO getPromoCodeById(Long id) {
        PromoCode promoCode = promoCodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PromoCode not found with id: " + id));
        return promoCodeMapper.toResponse(promoCode);
    }

    @Override
    public List<PromoCodeResponseDTO> getAllPromoCodes() {
        return promoCodeRepository.findAll()
                .stream()
                .map(promoCodeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletePromoCode(Long id) {
        PromoCode promoCode = promoCodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PromoCode not found with id: " + id));
        promoCodeRepository.delete(promoCode);
    }


    private String generatePromoCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder("PROMO-");
        for (int i = 0; i < 4; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
