package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.event.ProductLocationAssigned;
import com.ordermanagement.preparation.domain.exception.ProductServiceException;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.ProductEventPublisher;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductEventPublisher productEventPublisher;

    public void assignLocationToProduct(User user,
                                        ProductCode productCode,
                                        Location productLocation) {

        validateAdmin(user);
        ensureLocationIsFree(productLocation);

        Product product = findExistingProduct(productCode);
        product.setLocation(productLocation);

        updateCatalogWith(product);

        productEventPublisher.publish(ProductLocationAssigned.builder()
                .productCode(product.getCode())
                .location(product.getLocation().orElse(Location.UNASSIGNED))
                .timestamp(Instant.now())
                .build());
    }

    public Set<Product> findProductsWithoutLocation() {
        return productRepository.get().getProducts().stream()
                .filter(product -> product.getLocation().isEmpty())
                .collect(Collectors.toSet());
    }

    public Set<Product> findAllProducts() {
        return productRepository.get().getProducts();
    }

    private void validateAdmin(User user) {
        if (!user.role().isAdmin()) {
            throw ProductServiceException.unauthorizedAccess();
        }
    }

    private void ensureLocationIsFree(Location productLocation) {
        productRepository.findByLocation(productLocation).ifPresent(existingProduct -> {
            throw ProductServiceException.locationOccupied(formatLocation(productLocation), existingProduct.getCode().getValue());
        });
    }

    private Product findExistingProduct(ProductCode productCode) {
        return productRepository.findByCode(productCode)
                .orElseThrow(() -> ProductServiceException.productNotFound(productCode));
    }

    private void updateCatalogWith(Product updatedProduct) {
        ProductCatalog currentCatalog = productRepository.get();

        Set<Product> updatedProducts = currentCatalog.getProducts().stream()
                .map(existing -> existing.getCode().equals(updatedProduct.getCode())
                        ? updatedProduct
                        : existing)
                .collect(Collectors.toSet());

        productRepository.save(ProductCatalog.with(updatedProducts));
    }

    private String formatLocation(Location location) {
        return location.aisle().name() + String.format("%02d", location.shelf().value);
    }
}
