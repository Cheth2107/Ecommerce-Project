package com.ecommerce.CustomerService.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long CustomerId;

    private String custName;
    private Boolean isActive;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    public enum CustomerStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }


    public boolean canPlaceOrder() {
        return this.status == CustomerStatus.ACTIVE;
    }


}
