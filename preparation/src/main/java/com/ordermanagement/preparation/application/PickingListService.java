package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
public class PickingListService {

    private final ProductRepository productRepository;

    public List<Product> generatePickingListForNextFourHours() {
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

    public List<Product> getProductsByStorageLevel(StorageLevel level) {
        return productRepository.get().getProducts().stream()
                .filter(product -> !product.isPicked())
                .filter(product -> level.equals(product.getStorageLevel()))
                .toList();
    }
}

