package com.ecommerce.OrderService.service;

import com.ecommerce.OrderService.dto.OrderResponse;
import com.ecommerce.OrderService.dto.ProductResponse;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service

public class ProductService {

    private final RestTemplate restTemplate;

    public ProductService(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public void reduceQuantity(String productName, int quantity) {
        restTemplate.put(
                "http://localhost:8082/products/reduce-quantity?productName={name}&quantity={qty}",
                null,
                productName,quantity
        );
    }

    public ProductResponse getProductByName(String productName) {
        return restTemplate.getForObject(
                "http://localhost:8082/products/product-name/" + productName,
                ProductResponse.class
        );
    }


    public ProductResponse getProducts(String productName){
        String url = "http://localhost:8082/products/product-name/" + productName;
        return restTemplate.getForObject(url, ProductResponse.class);

    }

    public void increaseQuantity(Long productId, int quantity) {
        restTemplate.put(
                "http://localhost:8082/products/increase-quantity?productId={id}&quantity={qty}",
                null,
                productId, quantity
        );
    }
}
