package com.example.ex3.controller;

import com.example.ex3.dto.ProductRequest;
import com.example.ex3.entity.Product;
import com.example.ex3.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * API này thêm để tạo sản phẩm trước khi đặt hàng.
     * STAFF hoặc ADMIN được tạo.
     */
    @PostMapping
    public Product createProduct(@Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }
}