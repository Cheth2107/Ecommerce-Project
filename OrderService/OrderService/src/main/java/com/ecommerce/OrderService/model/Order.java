package com.ecommerce.OrderService.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_table")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private Long customerId;
    private Long productId;
    private int quantity;
    private double amount;


    private String status;


}
