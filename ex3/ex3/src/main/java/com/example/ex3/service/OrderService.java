package com.example.ex3.service;

import com.example.ex3.dto.CreateOrderRequest;
import com.example.ex3.dto.OrderItemRequest;
import com.example.ex3.dto.UpdateOrderStatusRequest;
import com.example.ex3.entity.*;
import com.example.ex3.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;

    private final UserRepository userRepository;

    public OrderEntity createOrder(CreateOrderRequest request, Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        OrderEntity order = OrderEntity.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal totalMoney = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy sản phẩm có id: " + itemRequest.getProductId()
                    ));

            BigDecimal priceBuy = product.getPrice();

            BigDecimal itemTotal = priceBuy.multiply(
                    BigDecimal.valueOf(itemRequest.getQuantity())
            );

            totalMoney = totalMoney.add(itemTotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceBuy(priceBuy)
                    .build();

            orderItems.add(orderItem);
        }

        order.setTotalMoney(totalMoney);
        order.setItems(orderItems);

        return orderRepository.save(order);
    }

    public List<OrderEntity> getMyOrders(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        return orderRepository.findByUser(user);
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    public OrderEntity updateStatus(Long id, UpdateOrderStatusRequest request) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng có id: " + id));

        order.setStatus(request.getStatus());

        return orderRepository.save(order);
    }
}
