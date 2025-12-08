
package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.ProductRequestDTO;
import com.spring.smartshop.dto.response.ProductResponseDTO;

import java.util.List;

public interface IProductService {
    ProductResponseDTO createProduct(ProductRequestDTO dto);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
    void softDeleteProduct(Long id);
    void hardDeleteProduct(Long id);
}
