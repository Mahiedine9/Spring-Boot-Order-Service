package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.dao.ProductDao;
import com.ordermanagement.preparation.infra.mappers.ProductDaoMapper;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class JpaProductRepositoryAdapter implements ProductRepository {

    private final JpaProductRepository jpaProductRepository;
    private final ProductDaoMapper productDaoMapper;

    @Override
    public Optional<Product> findByCode(ProductCode productCode) {
        return jpaProductRepository.findByProductCode(productCode.getValue())
                .map(productDaoMapper::toDomain);
    }

    @Override
    public Optional<Product> findByLocation(com.ordermanagement.preparation.domain.model.Location location) {
        return jpaProductRepository.findByLocation_AisleAndLocation_Shelf(location.aisle().name(), location.shelf().value)
                .map(productDaoMapper::toDomain);
    }

    @Override
    public List<Product> findByAisle(Aisle aisle) {
        return jpaProductRepository.findByLocation_Aisle(aisle.name())
                .stream()
                .map(productDaoMapper::toDomain)
                .toList();
    }

    @Override
    public void save(ProductCatalog catalog) {
        List<ProductDao> productDaos = catalog.getProducts().stream()
                .map(productDaoMapper::toDao)
                .toList();

        jpaProductRepository.deleteAll();
        jpaProductRepository.saveAll(productDaos);
    }

    @Override
    public ProductCatalog get() {
        Set<Product> products = jpaProductRepository.findAll().stream()
                .map(productDaoMapper::toDomain)
                .collect(Collectors.toSet());
        return ProductCatalog.with(products);
    }
}
