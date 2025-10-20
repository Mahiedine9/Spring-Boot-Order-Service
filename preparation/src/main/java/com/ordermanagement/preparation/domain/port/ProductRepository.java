package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findByCode(ProductCode productCode);

    Optional<Product> findByLocation(Location location);

    List<Product> findByAisle(Aisle aisle);

    void save(ProductCatalog productCatalog);

    ProductCatalog get();
}

