package com.example.ex3.controller;

import com.example.ex3.dto.CreateOrderRequest;
import com.example.ex3.dto.UpdateOrderStatusRequest;
import com.example.ex3.entity.OrderEntity;
import com.example.ex3.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * POST /api/orders
     * Chỉ CUSTOMER được đặt hàng.
     */
    @PostMapping
    public OrderEntity createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            Authentication authentication
    ) {
        return orderService.createOrder(request, authentication);
    }

    /**
     * GET /api/orders/my
     * CUSTOMER xem lịch sử đơn của bản thân.
     */
    @GetMapping("/my")
    public List<OrderEntity> getMyOrders(Authentication authentication) {
        return orderService.getMyOrders(authentication);
    }

    /**
     * GET /api/orders
     * STAFF và ADMIN xem tất cả đơn.
     */
    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return orderService.getAllOrders();
    }

    /**
     * PUT /api/orders/{id}/status
     * Chỉ STAFF được cập nhật trạng thái đơn.
     */
    @PutMapping("/{id}/status")
    public OrderEntity updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderStatusRequest request
    ) {
        return orderService.updateStatus(id, request);
    }
}
