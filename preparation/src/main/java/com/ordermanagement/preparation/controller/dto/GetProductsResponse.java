package com.ordermanagement.preparation.controller.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record GetProductsResponse(List<ProductDto> products) {
}
