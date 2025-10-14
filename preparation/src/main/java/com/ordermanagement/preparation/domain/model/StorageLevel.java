package com.ordermanagement.preparation.domain.model;

import lombok.ToString;

@ToString
public enum StorageLevel {
    AMBIENT,
    CHILLED,
    FROZEN;

    public static StorageLevel from(String value) {

        return switch (value) {
            case "courant", "ambient" -> AMBIENT;
            case "frais", "chilled" -> CHILLED;
            case "surgelés", "frozen" -> FROZEN;
            default -> throw new IllegalArgumentException("Unknown storage level: " + value);
        };
    }
}
