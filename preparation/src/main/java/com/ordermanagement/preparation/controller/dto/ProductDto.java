package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.Builder;

@Builder
public record ProductDto(String code, String name, Location location, StorageLevel storageLevel) {
    public static ProductDto from(Product product) {

        return ProductDto.builder()
                .code(product.getProductCode().getValue())
                .location(product.getLocation())
                .storageLevel(product.getStorageLevel())
                .build();
    }
}

