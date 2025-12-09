package com.spring.smartshop.service.impl;

import com.spring.smartshop.config.AppConts;
import com.spring.smartshop.dto.request.OrderRequestDTO;
import com.spring.smartshop.dto.response.OrderResponseDTO;
import com.spring.smartshop.entity.*;
import com.spring.smartshop.enums.CustomerTier;
import com.spring.smartshop.enums.OrderStatus;
import com.spring.smartshop.exception.ResourceNotFoundException;
import com.spring.smartshop.mapper.OrderItemMapper;
import com.spring.smartshop.mapper.OrderMapper;
import com.spring.smartshop.repository.*;
import com.spring.smartshop.service.interfaces.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements IOrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final ClientRepository clientRepository;
    private final PromoCodeRepository promoCodeRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Override
    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO dto) {

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));

        Order order = orderMapper.toEntity(dto);
        order.setClient(client);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setOrderNumber("ORD-" + System.currentTimeMillis());

        if (dto.getPromoCode() != null && !dto.getPromoCode().isBlank()) {
            PromoCode promoCode = promoCodeRepository.findPromoCodeByCode(dto.getPromoCode())
                    .orElseThrow(() -> new ResourceNotFoundException("Promo code not found "));

            if (promoCode.isActive()
                    && promoCode.getValidFrom().isBefore(LocalDateTime.now())
                    && promoCode.getValidUntil().isAfter(LocalDateTime.now())) {
                order.setPromoCode(promoCode);
            }
        }

        List<OrderItem> items = dto.getItems().stream().map(itemDTO -> {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            if (itemDTO.getQuantity() > product.getStock()) {
                throw new RuntimeException("Stock insufficient for product: " + product.getName());
            }
            product.setStock(product.getStock()-itemDTO.getQuantity());


            OrderItem item = orderItemMapper.toEntity(itemDTO);
            item.setOrder(order);
            item.setProduct(product);
            item.setUnitPrice(product.getUnitPrice());
            return item;
        }).collect(Collectors.toList());

        order.setOrderItems(items);

        order.calculateTotals();

        double loyaltyDiscount = calculateLoyaltyDiscount(client, order);

        double promoDiscount;
        if (order.getPromoCode() != null) {
            promoDiscount = calculatePromoDiscount(order, loyaltyDiscount);
        } else {
            promoDiscount = order.getSubTotal() * AppConts.DEFAULT_PROMOCODE;
        }

        double totalDiscount = loyaltyDiscount + promoDiscount;
        if (totalDiscount > order.getSubTotal()) totalDiscount = order.getSubTotal();
        order.setDiscountAmount(totalDiscount);

        if (totalDiscount > order.getSubTotal()) {
            totalDiscount = order.getSubTotal();
        }

        order.setDiscountAmount(totalDiscount);


        double amountAfterDiscount = order.getSubTotal() - totalDiscount;
        double tax = amountAfterDiscount * AppConts.TVA;
        order.setTaxAmount(tax);
        order.setTotalAmount(amountAfterDiscount + tax);
        order.setRemainingAmount(order.getTotalAmount());

        orderRepository.save(order);

        return orderMapper.toResponse(order);
    }

    private double calculateLoyaltyDiscount(Client client, Order order) {
        double discount = 0;
        double subTotal = order.getSubTotal();

        switch (client.getTier()) {
            case SILVER -> { if (subTotal >= 500) discount = subTotal * 0.05; }
            case GOLD -> { if (subTotal >= 800) discount = subTotal * 0.10; }
            case PLATINUM -> { if (subTotal >= 1200) discount = subTotal * 0.15; }
        }
        return discount;
    }

    private double calculatePromoDiscount(Order order, double loyaltyDiscount) {
        if (order.getPromoCode() == null) return 0;

        double percentage = order.getPromoCode().getDiscountPercentage() / 100.0;

        double amountAfterLoyalty = order.getSubTotal() - loyaltyDiscount;

        if (amountAfterLoyalty < 0) amountAfterLoyalty = 0;

        return amountAfterLoyalty * percentage;
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return orderMapper.toResponse(order);
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public OrderResponseDTO updateOrder(Long id, OrderRequestDTO dto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Cannot update order after confirmation");
        }

        order.calculateTotals();
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Only PENDING orders can be canceled");
        }

        order.setStatus(OrderStatus.CANCELED);
        orderRepository.save(order);
    }

    @Override
    @Transactional
    public void confirmOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Only PENDING orders can be confirmed");
        }

        if (order.getRemainingAmount() > 0) {
            throw new RuntimeException("Cannot confirm order: payment incomplete");
        }

        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);
        }

        updateClientStats(order.getClient(), order);
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);

    }

    public void updateClientStats(Client client, Order order) {
        client.setTotalOrders(client.getTotalOrders() + 1);
        client.setTotalSpent(client.getTotalSpent() + order.getTotalAmount());
        clientRepository.save(client);
        recalcClientTier(client);
    }

    private void recalcClientTier(Client client) {

        int orders = client.getTotalOrders();
        double spent = client.getTotalSpent();
        if (orders >= 20 || spent >= 15000) client.setTier(CustomerTier.PLATINUM);
        else if (orders >= 10 || spent >= 5000) client.setTier(CustomerTier.GOLD);
        else if (orders >= 3 || spent >= 1000) client.setTier(CustomerTier.SILVER);
        else client.setTier(CustomerTier.BASIC);
        clientRepository.save(client);

    }

}
