package com.ordermanagement.withdrawal.domain.exception;

public class ReadyOrderException extends RuntimeException {

    private ReadyOrderException(String message) {
        super(message);
    }

    public static ReadyOrderException notFound(Long orderId) {
        return new ReadyOrderException("Ready order not found with id: " + orderId);
    }

    public static ReadyOrderException noOrderForCustomer(String customerUserId) {
        return new ReadyOrderException("No ready order found for customer user id: " + customerUserId);
    }

    public static ReadyOrderException alreadyAssigned(Long orderId) {
        return new ReadyOrderException("Order with id " + orderId + " is already assigned to a pickup ticket");
    }

    public static ReadyOrderException notReady(Long orderId) {
        return new ReadyOrderException("Order with id " + orderId + " is not in READY status");
    }
}