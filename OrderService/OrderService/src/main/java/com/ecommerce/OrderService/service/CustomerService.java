package com.ecommerce.OrderService.service;

import com.ecommerce.OrderService.dto.CustomerResponse;
import com.ecommerce.OrderService.dto.ProductResponse;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CustomerService {
    private final RestTemplate restTemplate;

    public CustomerService(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public CustomerResponse getCustomer(String customerName){
        String url = "http://localhost:8083/customer/by-name/" + customerName + "/order-info";
        return restTemplate.getForObject(url, CustomerResponse.class);

    }
}
