package com.ecommerce.OrderService.exception;

public class CustomerInactiveException extends RuntimeException{
    public CustomerInactiveException(String message){
        super(message);
    }
}
