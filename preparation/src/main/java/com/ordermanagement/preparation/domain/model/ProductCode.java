package com.ordermanagement.preparation.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Objects;

@Getter
@ToString
@EqualsAndHashCode
public final class ProductCode {

    private final String value;

    private static final String VALID_PATTERN = "^[A-Z]\\d{3}$";

    private ProductCode(String value) {
        if (Objects.isNull(value) || !value.matches(VALID_PATTERN)) {
            throw new IllegalArgumentException(
                    "Invalid product code: must start with an uppercase letter followed by 3 digits (e.g., A123, P002), got '" + value + "'"
            );
        }
        this.value = value;
    }

    public static ProductCode from(String value) {
        return new ProductCode(value);
    }
}
