package com.ordermanagement.preparation.domain.exception;

import com.ordermanagement.preparation.domain.model.ProductCode;

public class ProductServiceException extends RuntimeException {

    public static final String UNAUTHORIZED_ACCESS = "Seul un administrateur peut effectuer cette opération";
    public static final String LOCATION_OCCUPIED = "Emplacement %s déjà occupé par le produit %s";
    public static final String PRODUCT_NOT_FOUND = "Produit %s introuvable";

    private ProductServiceException(String message) {
      super(message);
    }

    public static ProductServiceException unauthorizedAccess() {
      return new ProductServiceException(UNAUTHORIZED_ACCESS);
    }

    public static ProductServiceException locationOccupied(String productLocation, String productCode) {
      return new ProductServiceException(LOCATION_OCCUPIED.formatted(productLocation, productCode));
    }

    public static ProductServiceException productNotFound(ProductCode productCode) {
      return new ProductServiceException(PRODUCT_NOT_FOUND.formatted(productCode.getValue()));
    }
  }
