package com.ordermanagement.preparation.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class Product {

    private final ProductCode code;
    private Location location = Location.UNASSIGNED;

    private final String name; // TODO : is it really needed?

    public static Product from(ProductCode code, String name) {
        return new Product(code, name);
    }
}
