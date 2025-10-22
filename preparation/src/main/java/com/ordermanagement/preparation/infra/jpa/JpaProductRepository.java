package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.infra.dao.ProductDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaProductRepository extends JpaRepository<ProductDao, Long> {

    Optional<ProductDao> findByProductCode(String productCode);

    Optional<ProductDao> findByLocation_AisleAndLocation_Shelf(String aisle, Integer shelf);

    List<ProductDao> findByLocation_Aisle(String aisle);
}
