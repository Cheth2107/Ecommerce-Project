package com.ecommerce.CustomerService.service;

import com.ecommerce.CustomerService.dto.CustomerForOrderResponse;
import com.ecommerce.CustomerService.dto.CustomerRequest;
import com.ecommerce.CustomerService.dto.CustomerResponse;
import com.ecommerce.CustomerService.exception.BusinessException;
import com.ecommerce.CustomerService.exception.ResourceNotFoundException;
import com.ecommerce.CustomerService.model.Customer;
import com.ecommerce.CustomerService.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerForOrderResponse getCustomerForOrderByName(String customerName) {
        log.info("Fetching customer for name: {}", customerName);

        Customer customer = customerRepository.findByCustName(customerName)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + customerName));

        return CustomerForOrderResponse.builder()
                .customerId(customer.getCustomerId())
                .custName(customer.getCustName())
                .isActive(customer.getIsActive())
                .canPlaceOrder(customer.canPlaceOrder())
                .build();
    }

    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        Customer customer = new Customer();
        customer.setCustName(customerRequest.getCustName());
        customer.setStatus(customerRequest.getStatus());

        customer.setIsActive(customer.getStatus() == Customer.CustomerStatus.ACTIVE);

        Customer saved = customerRepository.save(customer);

        return CustomerResponse.builder()
                .customerId(saved.getCustomerId())
                .custName(saved.getCustName())
                .isActive(saved.getIsActive())
                .canPlaceOrder(saved.canPlaceOrder())
                .custStatus(saved.getStatus())
                .build();
    }

    public CustomerResponse getCustomerById(Long customerId) {
        log.info("Fetching customer by ID: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .custName(customer.getCustName())
                .isActive(customer.getIsActive())
                .canPlaceOrder(customer.canPlaceOrder())
                .custStatus(customer.getStatus())
                .build();
    }

    public CustomerResponse getCustomerForOrder(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));

        if (!customer.canPlaceOrder()) {
            throw new BusinessException("Customer is inactive and cannot place orders");
        }

        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .custName(customer.getCustName())
                .isActive(customer.getIsActive())
                .canPlaceOrder(customer.canPlaceOrder())
                .custStatus(customer.getStatus())
                .build();
    }

    public Boolean canPlaceOrder(Long customerId) {
        log.info("Checking if customer can place order. ID: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        return customer.canPlaceOrder();
    }
}