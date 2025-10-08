package com.ordermanagement.preparation.component;

import com.ordermanagement.preparation.domain.model.Product;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.Collections;
import java.util.Set;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class ProductCatalog {
    private final Set<Product> products;
    public static final ProductCatalog EMPTY = ProductCatalog.with(Collections.emptySet());
}
