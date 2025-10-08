package com.ecommerce.OrderService.controller;

import com.ecommerce.OrderService.dto.OrderRequest;
import com.ecommerce.OrderService.dto.OrderResponse;
import com.ecommerce.OrderService.model.Order;
import com.ecommerce.OrderService.repository.OrderRepository;
import com.ecommerce.OrderService.service.CustomerService;
import com.ecommerce.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
 private final OrderRepository orderRepository;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/get-status/{customerId}")
    public List<Order> getStatus(@PathVariable("customerId") Long customerId){
        return orderRepository.findOrdersByCustomerId(customerId);
    }
    @PostMapping("/place-order")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request){
        OrderResponse orderResponse = orderService.placeOrder(request);
        return ResponseEntity.ok(orderResponse);
    }

    @PostMapping("/cancel-order/{orderId}")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable Long orderId){
        return ResponseEntity.ok(orderService.cancelOrder(orderId));
    }
}
