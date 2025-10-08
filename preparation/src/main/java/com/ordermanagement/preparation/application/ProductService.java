package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.exception.ProductServiceException;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void assignLocationToProduct(User user,
                                        ProductCode productCode,
                                        Location productLocation) {

        if (!user.getRole().isAdmin()) {
            throw ProductServiceException.unauthorizedAccess();
        }

        productRepository.findByLocation(productLocation).ifPresent(existingProduct -> {
            throw ProductServiceException.locationOccupied(formatLocation(productLocation), existingProduct.getCode());
        });

        Product product = productRepository.findByCode(productCode)
                .orElseThrow(() -> ProductServiceException.productNotFound(productCode));

        product.setLocation(productLocation);

        ProductCatalog catalog = ProductCatalog.with(Set.of(product));

        productRepository.save(catalog);
    }

    private Set<Product> findProductsWithoutLocation() {
        return productRepository.get().getProducts().stream()
                .filter(product -> product.getLocation().isEmpty())
                .collect(Collectors.toSet());
    }

    private String formatLocation(Location location) {
        return location.getAisle().name() + String.format("%02d", location.getShelf().value);
    }
}
