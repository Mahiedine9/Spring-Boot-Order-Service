package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderPickingService {

    private final ProductRepository productRepository;

    public void validateAislePicking(Aisle aisle) {
        List<Product> productsInAisle = productRepository.findByAisle(aisle);

        if (productsInAisle.isEmpty()) {
            throw new IllegalArgumentException("No products found in aisle: " + aisle);
        }

        Set<Product> updatedProducts = productsInAisle.stream()
                .map(product -> product.withPicked(true))
                .collect(Collectors.toSet());

        productRepository.save(ProductCatalog.with(updatedProducts));
    }

    public boolean isPickingComplete(Aisle aisle) {
        List<Product> productsInAisle = productRepository.findByAisle(aisle);

        return !productsInAisle.isEmpty() &&
                productsInAisle.stream().allMatch(Product::isPicked);
    }

    public List<Product> generatePickingList() {
        return productRepository.get().getProducts().stream()
                .filter(product -> !product.isPicked())
                .toList();
    }

    public List<Product> getUnfinishedAisles() {
        Set<Product> allProducts = productRepository.get().getProducts();

        return allProducts.stream()
                .filter(product -> !product.isPicked() && product.getLocation() != null)
                .toList();
    }
}
