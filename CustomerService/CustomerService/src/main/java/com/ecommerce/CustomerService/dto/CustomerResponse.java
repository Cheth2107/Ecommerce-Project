package com.ecommerce.CustomerService.dto;

import com.ecommerce.CustomerService.model.Customer;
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
    private Boolean isActive;
    private Boolean canPlaceOrder;
    private Customer.CustomerStatus custStatus;
}