package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.OrderPickingService;
import com.ordermanagement.preparation.controller.dto.AislePickingStatusResponse;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.Aisle;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/picking")
public class OrderPickingResource {

    @NonNull
    private final OrderPickingService pickingService;

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/list")
    public GetProductsResponse generatePickingList() {
        List<ProductDto> products = pickingService.generatePickingList()
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/unfinished")
    public GetProductsResponse getUnfinishedAisles() {
        List<ProductDto> products = pickingService.getUnfinishedAisles()
                .stream()
                .map(ProductDto::from)
                .toList();
        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/aisles/{aisle}/validate")
    public void validateAislePicking(@PathVariable String aisle) {
        pickingService.validateAislePicking(Aisle.valueOf(aisle.toUpperCase()));
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/aisles/{aisle}/status")
    public AislePickingStatusResponse getAislePickingStatus(@PathVariable String aisle) {
        boolean complete = pickingService.isPickingComplete(Aisle.valueOf(aisle.toUpperCase()));
        return AislePickingStatusResponse.builder()
                .aisle(aisle)
                .complete(complete)
                .build();
    }
}