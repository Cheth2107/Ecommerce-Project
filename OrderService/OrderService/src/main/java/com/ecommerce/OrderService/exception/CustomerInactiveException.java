package com.ecommerce.OrderService.exception;

public class CustomerInactiveException extends Exception {
    public CustomerInactiveException(String message){
        super(message);
    }
}
