package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.OrderPickingService;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.Aisle;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/picking")
public class OrderPickingResource {

    @NonNull
    private final OrderPickingService pickingService;

    // US: "liste des produits à prélever dans les allées"
    @GetMapping("/list")
    public GetProductsResponse generatePickingList() {
        List<ProductDto> products = pickingService.generatePickingList()
                .stream().map(ProductDto::from).toList();
        return GetProductsResponse.builder().products(products).build();
    }

    // US: "facile d’identifier les allées non terminées"
    @GetMapping("/unfinished")
    public GetProductsResponse getUnfinishedAisles() {
        List<ProductDto> products = pickingService.getUnfinishedAisles()
                .stream().map(ProductDto::from).toList();
        return GetProductsResponse.builder().products(products).build();
    }

    // US: "valider le picking d’une allée complète"
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/aisles/{aisle}/validate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void validateAislePicking(@PathVariable String aisle) {
        pickingService.validateAislePicking(Aisle.valueOf(aisle.toUpperCase()));
    }

    // US: "savoir si une allée est terminée"
    @GetMapping("/aisles/{aisle}/complete")
    public boolean isPickingComplete(@PathVariable String aisle) {
        return pickingService.isPickingComplete(Aisle.valueOf(aisle.toUpperCase()));
    }
}