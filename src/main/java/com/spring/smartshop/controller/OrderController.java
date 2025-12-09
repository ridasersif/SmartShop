package com.spring.smartshop.controller;

import com.spring.smartshop.dto.request.OrderRequestDTO;
import com.spring.smartshop.dto.response.OrderResponseDTO;
import com.spring.smartshop.security.SessionManager;
import com.spring.smartshop.security.UserContext;
import com.spring.smartshop.service.interfaces.IOrderService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final IOrderService orderService;
    private final SessionManager sessionManager;
    private final UserContext userContext;

    // ========================================
    // Create order (ADMIN only)
    // ========================================
    @PostMapping
    public OrderResponseDTO createOrder(@RequestBody OrderRequestDTO dto, HttpSession session) {
        userContext.checkAdmin(session);
        return orderService.createOrder(dto);
    }

    // ========================================
    // Get order by ID
    // ========================================
    @GetMapping("/{id}")
    public OrderResponseDTO getOrder(@PathVariable Long id, HttpSession session) {
        return orderService.getOrderById(id);
    }

    // ========================================
    // Get all orders (ADMIN only)
    // ========================================
    @GetMapping
    public List<OrderResponseDTO> getAllOrders(HttpSession session) {
        userContext.checkAdmin(session);
        return orderService.getAllOrders();
    }

    // ========================================
    // Update order (ADMIN only, PENDING only)
    // ========================================
    @PutMapping("/{id}")
    public OrderResponseDTO updateOrder(@PathVariable Long id,
                                        @RequestBody OrderRequestDTO dto,
                                        HttpSession session) {
        userContext.checkAdmin(session);
        return orderService.updateOrder(id, dto);
    }

    // ========================================
    // Cancel order (ADMIN only, PENDING only)
    // ========================================
    @DeleteMapping("/{id}/cancel")
    public void cancelOrder(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        orderService.cancelOrder(id);
    }

    // ========================================
    // Confirm order (ADMIN only, full payment)
    // ========================================
    @PostMapping("/{id}/confirm")
    public void confirmOrder(@PathVariable Long id, HttpSession session) {
        userContext.checkAdmin(session);
        orderService.confirmOrder(id);
    }
}
