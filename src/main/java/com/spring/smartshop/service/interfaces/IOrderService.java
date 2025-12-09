package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.OrderRequestDTO;
import com.spring.smartshop.dto.response.OrderResponseDTO;
import java.util.List;

public interface IOrderService {

    OrderResponseDTO createOrder(OrderRequestDTO dto);

    OrderResponseDTO getOrderById(Long id);

    List<OrderResponseDTO> getAllOrders();

    OrderResponseDTO updateOrder(Long id, OrderRequestDTO dto);

    void cancelOrder(Long id);

    void confirmOrder(Long id);
}
