package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.port.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class InMemoryProductRepository implements ProductRepository {

    private ProductCatalog productCatalog = ProductCatalog.with(Set.of(
            Product.builder()
                    .productCode(ProductCode.from("A001"))
                    .build(),
            Product.builder()
                    .productCode(ProductCode.from("A501"))
                    .build(),
            Product.builder()
                    .productCode(ProductCode.from("A541"))
                    .build())
    );

    @Override
    public void save(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    @Override
    public ProductCatalog get() {
        return this.productCatalog;
    }

    @Override
    public Optional<Product> findByCode(ProductCode productCode) {
        return productCatalog.getProducts().stream()
                .filter(product -> product.getProductCode().getValue().equals(productCode.getValue()))
                .findFirst();
    }

    @Override
    public Optional<Product> findByLocation(Location location) {
        return productCatalog.getProducts().stream()
                .filter(product -> location.equals(product.getLocation()))
                .findFirst();
    }

    @Override
    public List<Product> findByAisle(Aisle aisle) {
        return productCatalog.getProducts().stream()
                .filter(product -> aisle.equals(product.getLocation().aisle()))
                .toList();
    }
}
