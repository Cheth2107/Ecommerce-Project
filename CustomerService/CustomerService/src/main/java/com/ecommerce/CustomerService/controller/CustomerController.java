package com.ecommerce.CustomerService.controller;

import com.ecommerce.CustomerService.dto.CustomerForOrderResponse;
import com.ecommerce.CustomerService.dto.CustomerRequest;
import com.ecommerce.CustomerService.dto.CustomerResponse;
import com.ecommerce.CustomerService.exception.ResourceNotFoundException;
import com.ecommerce.CustomerService.model.Customer;
import com.ecommerce.CustomerService.repository.CustomerRepository;
import com.ecommerce.CustomerService.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerRepository customerRepository;

    @GetMapping
    public List<Customer> getAllCutomers()
    {
        return customerRepository.findAll();
    }
    @GetMapping("/by-name/{customerName}/order-info")
    public ResponseEntity<CustomerResponse> getCustomerForOrderByName(@PathVariable String customerName) {
        Customer customer = customerRepository.findByCustName(customerName)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        CustomerResponse response = CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .custName(customer.getCustName())
                .isActive(customer.getIsActive())
                .canPlaceOrder(customer.canPlaceOrder())
                .custStatus(customer.getStatus())
                .build();

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{customerId}/order-info")
    public ResponseEntity<CustomerResponse> getCustomerForOrder(@PathVariable Long customerId){
        return ResponseEntity.ok(customerService.getCustomerForOrder(customerId));
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long customerId){
        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }

    @GetMapping("/{customerId}/can-place-order")
    public ResponseEntity<Boolean> canCustomerPlaceOrder(@PathVariable Long customerId){
        return ResponseEntity.ok(customerService.canPlaceOrder(customerId));
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse customerResponse = customerService.createCustomer(customerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerResponse);
    }
}
