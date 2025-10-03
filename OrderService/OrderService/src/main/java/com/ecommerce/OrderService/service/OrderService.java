package com.ecommerce.OrderService.service;

import com.ecommerce.OrderService.dto.*;
import com.ecommerce.OrderService.exception.CustomerInactiveException;
import com.ecommerce.OrderService.model.Order;
import com.ecommerce.OrderService.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderResponse placeOrder(OrderRequest request){
        CustomerResponse customer = customerService.getCustomer(request.getCustomerName());
        if (customer == null || customer.getCustStatus() != CustomerStatus.ACTIVE) {
            throw new CustomerInactiveException("Customer is inactive and cannot place orders");
        }


        ProductResponse product = productService.getProducts(request.getProductName());
        if(product == null){
            throw new RuntimeException("Product not found");
        }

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
                .status("Order is placed successfully")
                .build();
    }
}
