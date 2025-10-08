package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void assignLocationToProduct(User user,
                                        String productCode,
                                        Location productLocation) {

        if (!user.getRole().isAdmin()) {
            throw new IllegalArgumentException("Seul un administrateur peut assigner un emplacement");
        }

        productRepository.findByLocation(productLocation).ifPresent(existingProduct -> {
            throw new IllegalArgumentException("Emplacement " + formatLocation(productLocation) + " déjà occupé par le produit " + existingProduct.getCode());
        });

        Product product = productRepository.findByCode(productCode)
                .orElseThrow(() -> new IllegalArgumentException("Produit " + productCode + " introuvable"));

        product.setLocation(productLocation);

        productRepository.save(product);
    }

    private String formatLocation(Location location) {
        return location.getAisle().name() + String.format("%02d", location.getShelf().value);
    }
}
