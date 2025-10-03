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

    public ProductResponse getProducts(String productName){
        String url = "http://localhost:8082/products/product-name/" + productName;
        return restTemplate.getForObject(url, ProductResponse.class);

    }
}
