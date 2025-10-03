package com.ecommerce.OrderService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private String customerName;
    private Long orderId;
    private String productName;
    private int quantity;
    private String status;
    private double amount;

}
