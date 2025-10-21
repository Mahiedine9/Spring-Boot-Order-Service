package com.ordermanagement.withdrawal.domain.model;

public enum OrderStatus {
    PENDING,
    READY_TO_DELIVER,
    DELIVERED;

    public static OrderStatus from(String value) {

        return switch (value) {
            case "En préparation" -> PENDING;
            case "Prête à livrer" -> READY_TO_DELIVER;
            case "Livrée" -> DELIVERED;
            default -> throw new IllegalArgumentException("Unknown order status: " + value);
        };
    }

    public boolean isReadyToDeliver() {
        return this == READY_TO_DELIVER;
    }
}