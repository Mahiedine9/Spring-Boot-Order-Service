package com.ordermanagement.withdrawal.domain.exception;

public class DeliveryException extends RuntimeException {

    private DeliveryException(String message) {
        super(message);
    }

    public static DeliveryException notFound(Long id) {
        return new DeliveryException("Delivery " + id + " not found");
    }
}