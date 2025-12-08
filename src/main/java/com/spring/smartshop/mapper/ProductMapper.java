// ProductMapper.java
package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.ProductRequestDTO;
import com.spring.smartshop.dto.response.ProductResponseDTO;
import com.spring.smartshop.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequestDTO dto);

    ProductResponseDTO toResponse(Product product);
}
