package com.ordermanagement.preparation.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class LockerNumber {

    private final Integer value;

    public static LockerNumber from(Integer value) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Casier number cannot be null or negative");
        }
        return new LockerNumber(value);
    }
}
