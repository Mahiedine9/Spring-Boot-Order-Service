package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import lombok.Builder;

@Builder
public record ProductDto(String code, String name, Location location) {
    public static ProductDto from(Product product) {

        Location location = product.getLocation().orElse(Location.EMPTY);

        return ProductDto.builder()
                .code(product.getCode())
                .name(product.getName())
                .location(location)
                .build();
    }
}

