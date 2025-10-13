package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    // TODO : Update with real catalog initialisation or from the db

    private ProductCatalog productCatalog = ProductCatalog.with(Set.of(
            Product.from(ProductCode.from("A001"), "Product 1"),
            Product.from(ProductCode.from("A501"), "Product 2"),
            Product.from(ProductCode.from("A541"), "Product 3")
            )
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
                .filter(product -> product.getCode().getValue().equals(productCode.getValue()))
                .findFirst();
    }

    @Override
    public Optional<Product> findByLocation(Location location) {
        return productCatalog.getProducts().stream()
                .filter(p -> location.equals(p.getLocation().orElse(null)))
                .findFirst();
    }
}
