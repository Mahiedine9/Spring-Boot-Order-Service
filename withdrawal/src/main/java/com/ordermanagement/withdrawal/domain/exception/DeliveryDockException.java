package com.ordermanagement.withdrawal.domain.exception;

public class DeliveryDockException extends RuntimeException {

    private DeliveryDockException(String message) {
        super(message);
    }

    public static DeliveryDockException notFound(Integer number) {
        return new DeliveryDockException("Delivery dock " + number + " not found");
    }

    public static DeliveryDockException alreadyExists(Integer number) {
        return new DeliveryDockException("Delivery dock " + number + " already exists");
    }

    public static DeliveryDockException noAvailableDock() {
        return new DeliveryDockException("No available delivery dock found");
    }
}
