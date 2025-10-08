package com.ordermanagement.preparation.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NonNull;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Shelf {
    @NonNull
    public final Integer value;

    public static Shelf of(int value) {
        if (value < 0 || value > 99) throw new IllegalArgumentException("Shelf value must be between 0 and 99.");

        return new Shelf(value);
    }
}
