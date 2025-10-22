package com.ordermanagement.preparation.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@RequiredArgsConstructor
public enum StorageLevel {
    AMBIENT(1),
    CHILLED(2),
    FROZEN(3);

    private final int priority;

    public static StorageLevel from(String value) {

        return switch (value.toLowerCase()) {
            case "courant", "ambient" -> AMBIENT;
            case "frais", "chilled" -> CHILLED;
            case "surgelés", "frozen" -> FROZEN;
            default -> throw new IllegalArgumentException("Unknown storage level: " + value);
        };
    }
}
