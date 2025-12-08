package com.spring.smartshop.controller;

import com.spring.smartshop.dto.request.ProductRequestDTO;
import com.spring.smartshop.dto.response.ProductResponseDTO;
import com.spring.smartshop.security.UserContext;
import com.spring.smartshop.service.interfaces.IProductService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;
    private final UserContext userContext;

    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Admin-only endpoints
    @PostMapping
    public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO dto, HttpSession session) {
        userContext.checkAdmin(session);
        return productService.createProduct(dto);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Long id, @RequestBody ProductRequestDTO dto, HttpSession session) {
        userContext.checkAdmin(session);
        return productService.updateProduct(id, dto);
    }

    @DeleteMapping("/soft/{id}")
    public void softDelete(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        productService.softDeleteProduct(id);
    }

    @DeleteMapping("/hard/{id}")
    public void hardDelete(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        productService.hardDeleteProduct(id);
    }
}
