package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.OrderRequestDTO;
import com.spring.smartshop.dto.response.OrderResponseDTO;
import com.spring.smartshop.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class})
public interface OrderMapper {

    @Mapping(target = "orderItems", ignore = true)
    @Mapping(target = "orderNumber", ignore = true)
    @Mapping(target = "orderDate", ignore = true)
    @Mapping(target = "subTotal", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "remainingAmount", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "promoCode", ignore = true)
    Order toEntity(OrderRequestDTO dto);



    @Mapping(source = "client.id", target = "clientId")
    @Mapping(source = "client.name", target = "clientName")
    @Mapping(source = "orderItems", target = "items")
    @Mapping(source = "promoCode.code", target = "promoCode")
    @Mapping(source = "id", target = "orderId")


    OrderResponseDTO toResponse(Order order);
}
