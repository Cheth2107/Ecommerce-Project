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
public class CustomerRequest {
    private String custName;
    private Boolean isActive;
    private Customer.CustomerStatus status;
}