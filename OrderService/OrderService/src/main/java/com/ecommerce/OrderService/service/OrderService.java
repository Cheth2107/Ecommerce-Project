package com.ecommerce.OrderService.service;

import com.ecommerce.OrderService.dto.*;
import com.ecommerce.OrderService.exception.CustomerInactiveException;
import com.ecommerce.OrderService.model.Order;
import com.ecommerce.OrderService.exception.NotInStockException;
import com.ecommerce.OrderService.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, CustomerService customerService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.productService = productService;
    }

    public OrderResponse placeOrder(OrderRequest request) {
        // 1. Get customer
        CustomerResponse customer = customerService.getCustomer(request.getCustomerName());
        if (customer == null || customer.getCustStatus() != CustomerStatus.ACTIVE) {
            try {
                throw new CustomerInactiveException("Customer is inactive and cannot place orders");
            } catch (CustomerInactiveException e) {
                throw new RuntimeException(e);
            }
        }

        // 2. Get product
        ProductResponse product = productService.getProductByName(request.getProductName());
        if (product == null) {
            throw new RuntimeException("Product not found");
        }
        if (product.getQuantity() < request.getQuantity()) {
            try {
                throw new NotInStockException("Not enough stock available");
            } catch (NotInStockException e) {
                throw new RuntimeException(e);
            }
        }

        // 3. Reduce stock in ProductService
        productService.reduceQuantity(request.getProductName(), request.getQuantity());

        // 4. Save order
        double totalAmt = request.getQuantity() * product.getProductPrice();
        Order order = Order.builder()
                .customerId(customer.getCustomerId())
                .productId(product.getProductId())
                .quantity(request.getQuantity())
                .amount(totalAmt)
                .status("PLACED")
                .build();
        orderRepository.save(order);

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .customerName(customer.getCustName())
                .productName(product.getProductName())
                .quantity(request.getQuantity())
                .amount(totalAmt)
                .status("Order placed successfully")
                .build();
    }

    public OrderResponse cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id" + orderId));

        if(!"PLACED".equals(order.getStatus())){
            throw new RuntimeException("Order status is not PLACED");
        }

        productService.increaseQuantity(order.getProductId(), order.getQuantity());

        order.setStatus("CANCELED");
        orderRepository.save(order);

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .customerName("Customer ID: " + order.getCustomerId())
                .productName("Customer ID: " + order.getProductId())
                .quantity(order.getQuantity())
                .amount(order.getAmount())
                .status("Order cancelled successfully")
                .build();
    }
}
