package com.ecommerce.ProductService.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private Double productPrice;
    private Integer quantity;

    @Transient
    public Boolean isAvailable() {
        return this.quantity != null && this.quantity > 0;
    }
}
