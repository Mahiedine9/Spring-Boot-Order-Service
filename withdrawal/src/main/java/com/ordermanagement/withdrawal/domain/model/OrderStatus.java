// Java
// File: `withdrawal/src/main/java/com/ordermanagement/withdrawal/domain/model/OrderStatus.java`
package com.ordermanagement.withdrawal.domain.model;

public enum OrderStatus {
    PENDING,
    READY_TO_DELIVER,

    WAITING_AT_DOCK,

    DELIVERED;

    public static OrderStatus from(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Unknown order status: " + status);
        }

        // Remove invisible/control characters and NBSP, then normalize whitespace
        String cleaned = status.replaceAll("[\\p{C}\\u00A0]", "");
        String normalized = cleaned.trim().toUpperCase().replace('-', '_').replaceAll("\\s+", "_");

        try {
            return OrderStatus.valueOf(normalized);
        } catch (IllegalArgumentException ignored) {
        }

        switch (normalized) {
            case "READY_FOR_PICKUP":
                return READY_TO_DELIVER;
            case "READY":
                return READY_TO_DELIVER;
            default:
                throw new IllegalArgumentException("Unknown order status: " + status);
        }
    }

    public boolean isReadyToDeliver() {
        return this == READY_TO_DELIVER;
    }
}