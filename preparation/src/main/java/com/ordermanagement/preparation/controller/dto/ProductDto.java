package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.Builder;

@Builder
public record ProductDto(String productCode,
                         String productLabel,
                         Location location,
                         StorageLevel storageLevel,
                         Integer productQuantity,
                         Integer lockerNumber,
                         boolean isPicked) {
    public static ProductDto from(Product product) {

        return ProductDto.builder()
                .productCode(product.getProductCode().getValue())
                .productLabel(product.getProductLabel())
                .location(product.getLocation())
                .storageLevel(product.getStorageLevel())
                .productQuantity(product.getProductQuantity())
                .lockerNumber(product.getLockerNumber())
                .isPicked(product.isPicked())
                .build();
    }
}

