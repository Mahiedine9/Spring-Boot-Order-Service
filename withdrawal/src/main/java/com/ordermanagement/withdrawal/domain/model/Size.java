package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@Builder
@EqualsAndHashCode
public class Size {
    private final double length;
    private final double width;

    public static Size of(double length, double width) {
        return Size.builder()
                .length(length)
                .width(width)
                .build();
    }
}
