package com.ordermanagement.preparation.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Optional;

@Setter
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class Product {

    private final ProductCode code;
    private Location location;

    private final String name; // TODO : is it really needed?

    public Optional<Location> getLocation() {
        return Optional.ofNullable(location);
    }

    public static Product from(ProductCode code, String name) {
        return new Product(code, name);
    }
}
