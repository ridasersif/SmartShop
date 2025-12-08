package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.PromoCodeRequestDTO;
import com.spring.smartshop.dto.response.PromoCodeResponseDTO;
import com.spring.smartshop.entity.PromoCode;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PromoCodeMapper {

    PromoCodeMapper INSTANCE = Mappers.getMapper(PromoCodeMapper.class);

    PromoCode toEntity(PromoCodeRequestDTO dto);

    PromoCodeResponseDTO toResponse(PromoCode entity);
}
