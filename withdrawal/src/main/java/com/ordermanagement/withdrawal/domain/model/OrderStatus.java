package com.ordermanagement.withdrawal.domain.model;

import java.util.Objects;

public enum OrderStatus {
    PENDING,
    READY_TO_DELIVER,
    DELIVERED;

    public static OrderStatus from(String value) {

        return switch (value) {
            case "En préparation" -> PENDING;
            case "Prête à livrer" -> READY_TO_DELIVER;
            default -> throw new IllegalArgumentException("Unknown order status: " + value);
        };
    }

    public boolean isReadyToDeliver() {
        return Objects.equals(this, READY_TO_DELIVER);
    }
}
