package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<ProductCode, Product> productsByCode = new HashMap<>();
    private final Map<Location, Product> productsByLocation = new HashMap<>();

    private ProductCatalog productCatalog = ProductCatalog.EMPTY;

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
        return Optional.ofNullable(productsByCode.get(productCode));
    }

    @Override
    public Optional<Product> findByLocation(Location location) {
        return Optional.ofNullable(productsByLocation.get(location));
    }
}
