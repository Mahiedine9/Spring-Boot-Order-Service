package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@Builder
@EqualsAndHashCode
public class Coordinate {
    private final double x;
    private final double y;

    public static Coordinate of(double x, double y) {
        return Coordinate.builder()
                .x(x)
                .y(y)
                .build();
    }
}
