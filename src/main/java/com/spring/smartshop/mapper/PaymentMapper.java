package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.PaymentRequestDTO;
import com.spring.smartshop.dto.response.PaymentResponseDTO;
import com.spring.smartshop.entity.Payment;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    // RequestDTO -> Entity
    @Mapping(source = "orderId", target = "order.id")
    Payment toEntity(PaymentRequestDTO dto);

    // Entity -> ResponseDTO
    @Mapping(source = "order.id", target = "orderId")
    PaymentResponseDTO toDTO(Payment entity);
}
