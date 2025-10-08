package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;

import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findByCode(String code);

    Optional<Product> findByLocation(Location location);

    void save(Product product);

}

