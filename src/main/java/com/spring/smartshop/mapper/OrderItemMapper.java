package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.OrderItemDTO;
import com.spring.smartshop.dto.response.OrderItemResponseDTO;
import com.spring.smartshop.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface  OrderItemMapper {

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    OrderItem toEntity(OrderItemDTO dto);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "quantity", target = "quantity")
    @Mapping(source = "unitPrice", target = "unitPrice")
    @Mapping(expression = "java(orderItem.getTotal())", target = "total")
    OrderItemResponseDTO toResponse(OrderItem orderItem);
}



