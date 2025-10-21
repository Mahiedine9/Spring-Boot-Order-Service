package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.controller.dto.AssignStorageLevelResponse;
import com.ordermanagement.preparation.controller.dto.LocationDto;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.controller.dto.AssignLocationResponse;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductResource {

    @NonNull
    private final ProductService productService;

    // US : Admin — "Fournir une liste des produits dont l’emplacement n’est pas encore défini."
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public GetProductsResponse getProductsWithoutLocation() {
        final List<ProductDto> products = productService.findProductsWithoutLocation()
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    // US : (utile back-office) — lister tous les produits (pas strictement requis, mais pratique)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public GetProductsResponse getAllProducts() {
        final List<ProductDto> products = productService.findAllProducts()
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    // US : Admin — "permettre la saisie de localisation des produits" + contrainte d’unicité
    //        Si l’emplacement est déjà pris, ProductService lève une ProductServiceException avec le produit concerné.
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{productCode}/location/{productLocation}")
    public AssignLocationResponse assignLocation(
            @PathVariable String productCode,
            @PathVariable String productLocation) {

        Location location = Location.from(productLocation);

        productService.assignLocationToProduct(
                ProductCode.from(productCode),
                location
        );

        return AssignLocationResponse.builder()
                .productCode(productCode)
                .location(LocationDto.from(location))
                .build();
    }

    // US : Admin — "permettre la saisie et la modification du niveau de conservation température des produits"
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{productCode}/storageLevel/{storageLevel}")
    public AssignStorageLevelResponse assignStorageLevel(
            @PathVariable String productCode,
            @PathVariable String storageLevel) {

        StorageLevel level = StorageLevel.from(storageLevel);

        productService.assignStorageLevelToProduct(
                ProductCode.from(productCode),
                level
        );

        return AssignStorageLevelResponse.builder()
                .productCode(productCode)
                .storageLevel(level)
                .build();
    }
}
