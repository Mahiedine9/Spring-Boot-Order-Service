package com.ordermanagement.withdrawal.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class OrderNumber {
    private final Integer value;

    public static OrderNumber from(Integer value) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Order number cannot be null or empty");
        }
        return new OrderNumber(value);
    }
}
