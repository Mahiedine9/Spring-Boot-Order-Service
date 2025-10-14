package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import lombok.Builder;

@Builder
public record ProductDto(String code, String name, Location location) {
    public static ProductDto from(Product product) {

        return ProductDto.builder()
                .code(product.getCode().getValue())
                .name(product.getName())
                .location(product.getLocation())
                .build();
    }
}

