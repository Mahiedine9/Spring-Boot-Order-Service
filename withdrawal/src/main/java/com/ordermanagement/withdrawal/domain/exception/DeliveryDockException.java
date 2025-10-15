package com.ordermanagement.withdrawal.domain.exception;

public class DeliveryDockException extends RuntimeException {

    public static final String UNAUTHORIZED_ACCESS = "Seul un administrateur peut assigner un emplacement";
    private DeliveryDockException(String message) {
        super(message);
    }

    public static DeliveryDockException notFound(Integer number) {
        return new DeliveryDockException("Delivery dock " + number + " not found");
    }

    public static DeliveryDockException alreadyExists(Integer number) {
        return new DeliveryDockException("Delivery dock " + number + " already exists");
    }

    public static DeliveryDockException unauthorizedAccess() {
        return new DeliveryDockException(UNAUTHORIZED_ACCESS);
    }
}
