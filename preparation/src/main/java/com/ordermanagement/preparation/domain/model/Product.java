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
    private final String code;
    private final String name;
    private Location location;

    public Optional<Location> getLocation() {
        return Optional.ofNullable(location);
    }

    public static Product from(String code, String name) {
        return new Product(code, name);
    }
}
