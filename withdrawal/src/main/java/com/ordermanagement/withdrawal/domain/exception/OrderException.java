package com.ordermanagement.withdrawal.domain.exception;

public class OrderException extends RuntimeException {

    private OrderException(String message) {
        super(message);
    }

    public static OrderException notFound(Long orderId) {
        return new OrderException("No order ready not found with id: " + orderId);
    }

    public static OrderException noOrderForCustomer(String customerUserId) {
        return new OrderException("No order ready found for customer user id: " + customerUserId);
    }

    public static OrderException alreadyAssigned(Long orderId) {
        return new OrderException("Order with id " + orderId + " is already assigned to a pickup ticket");
    }

    public static OrderException notReady(Long orderId) {
        return new OrderException("Order with id " + orderId + " is not in READY status");
    }
}