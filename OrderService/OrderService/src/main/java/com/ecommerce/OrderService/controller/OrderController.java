package com.ecommerce.OrderService.controller;

import com.ecommerce.OrderService.dto.OrderRequest;
import com.ecommerce.OrderService.dto.OrderResponse;
import com.ecommerce.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        OrderResponse orderResponse = orderService.placeOrder(request);
        return ResponseEntity.ok(orderResponse);
    }
}
