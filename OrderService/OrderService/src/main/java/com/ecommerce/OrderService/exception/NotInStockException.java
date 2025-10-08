package com.ecommerce.OrderService.exception;

public class NotInStockException extends Throwable {
    public NotInStockException(String notEnoughStockAvailable) {
        super(notEnoughStockAvailable);
    }
}
