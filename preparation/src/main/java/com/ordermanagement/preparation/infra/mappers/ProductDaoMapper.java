package com.ordermanagement.preparation.infra.mappers;

import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.infra.dao.LocationDao;
import com.ordermanagement.preparation.infra.dao.ProductDao;

public class ProductDaoMapper {

    public ProductDao toDao(Product product) {
        if (product == null) return null;

        return ProductDao.builder()
                .productCode(product.getProductCode().getValue())
                .productLabel(product.getProductLabel())
                .location(toLocationDao(product.getLocation()))
                .storageLevel(product.getStorageLevel() != null ? product.getStorageLevel().name() : null)
                .productQuantity(product.getProductQuantity())
                .lockerNumber(product.getLockerNumber())
                .picked(product.isPicked())
                .build();
    }

    public Product toDomain(ProductDao productDao) {
        if (productDao == null) return null;

        return Product.builder()
                .productCode(ProductCode.from(productDao.getProductCode()))
                .productLabel(productDao.getProductLabel())
                .location(toLocationDomain(productDao.getLocation()))
                .storageLevel(productDao.getStorageLevel() != null ? StorageLevel.valueOf(productDao.getStorageLevel()) : null)
                .productQuantity(productDao.getProductQuantity())
                .lockerNumber(productDao.getLockerNumber())
                .isPicked(productDao.isPicked())
                .build();
    }

    private LocationDao toLocationDao(Location location) {
        if (location == null) return null;
        return new LocationDao(location.aisle().name(), location.shelf().value);
    }

    private Location toLocationDomain(LocationDao dao) {
        if (dao == null) return null;
        return Location.of(Aisle.valueOf(dao.getAisle()), dao.getShelf() != null ? Shelf.of(dao.getShelf()) : null);
    }
}
