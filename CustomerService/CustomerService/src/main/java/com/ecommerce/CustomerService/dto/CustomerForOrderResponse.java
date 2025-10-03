package com.ecommerce.CustomerService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerForOrderResponse {
    private Long customerId;
    private String custName;
    private Boolean isActive;
    private Boolean canPlaceOrder;
}

