package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.domain.Location;
import com.ordermanagement.preparation.domain.Product;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<String, Product> productsByCode = new HashMap<>();
    private final Map<Location, Product> productsByLocation = new HashMap<>();

    @Override
    public Optional<Product> findByCode(String code) {
        return Optional.ofNullable(productsByCode.get(code));
    }

    @Override
    public Optional<Product> findByLocation(Location location) {
        return Optional.ofNullable(productsByLocation.get(location));
    }

    @Override
    public void save(Product product) {
        // Remove old location mapping if changing location
        product.getLocation().ifPresent(productsByLocation::remove);

        productsByCode.put(product.getCode(), product);
        product.getLocation().ifPresent(loc -> productsByLocation.put(loc, product));
    }

    // For testing or initialization
    public void addProduct(Product product) {
        productsByCode.put(product.getCode(), product);
    }
}
