package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.domain.Location;
import com.ordermanagement.preparation.domain.Product;
import com.ordermanagement.preparation.domain.Role;
import com.ordermanagement.preparation.domain.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public void assignLocationToProduct(User user, String productCode, Location location) {
        // Only admins can assign locations
        if (user.getRole() != Role.ADMIN) {
            throw new IllegalArgumentException("Seul un administrateur peut assigner un emplacement");
        }

        // Check if the location is already taken
        repository.findByLocation(location).ifPresent(existingProduct -> {
            throw new IllegalArgumentException(
                    "Emplacement " + location + " déjà occupé par le produit " + existingProduct.getCode()
            );
        });

        // Get the product
        Product product = repository.findByCode(productCode)
                .orElseThrow(() -> new IllegalArgumentException("Produit " + productCode + " introuvable"));

        // Assign location
        product.setLocation(location);

        // Persist changes
        repository.save(product);
    }
}
