// ProductServiceImpl.java
package com.spring.smartshop.service.impl;

import com.spring.smartshop.dto.request.ProductRequestDTO;
import com.spring.smartshop.dto.response.ProductResponseDTO;
import com.spring.smartshop.entity.Product;
import com.spring.smartshop.exception.ResourceNotFoundException;
import com.spring.smartshop.mapper.ProductMapper;
import com.spring.smartshop.repository.ProductRepository;
import com.spring.smartshop.service.interfaces.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        // Validation: nom unique
        if (productRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Ce produit existe déjà !");
        }

        Product product = productMapper.toEntity(dto);
        productRepository.save(product);
        return productMapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product product = productRepository.findById(id)
                .filter(Product::getActive)
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé avec ID: " + id));

        // Validation: nom unique si modifié
        if (!product.getName().equals(dto.getName()) && productRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Ce produit existe déjà !");
        }

        product.setName(dto.getName());
        product.setUnitPrice(dto.getUnitPrice());
        product.setStock(dto.getStock());
        productRepository.save(product);

        return productMapper.toResponse(product);
    }



    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .filter(Product::getActive)
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé avec ID: " + id));
        return productMapper.toResponse(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findByActiveTrue()
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void softDeleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé avec ID: " + id));
        product.softDelete();
        productRepository.save(product);
    }

    @Override
    @Transactional
    public void hardDeleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé avec ID: " + id));
        productRepository.delete(product);
    }
}
