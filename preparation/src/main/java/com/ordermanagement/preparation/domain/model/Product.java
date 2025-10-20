package com.ordermanagement.preparation.domain.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.With;

@With
@Setter
@Getter
@Builder
@EqualsAndHashCode
public class Product {
    private final ProductCode productCode;
    private Location location;
    private StorageLevel storageLevel;
    boolean picked;
}
