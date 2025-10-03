package com.ecommerce.OrderService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {
    private Long customerId;
    private String custName;
    private Boolean IsActive;
    private Boolean canPlaceOrder;
    private CustomerStatus custStatus;
}
