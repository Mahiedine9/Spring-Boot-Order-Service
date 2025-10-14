package com.ordermanagement.preparation.domain.event;

import com.ordermanagement.preparation.domain.model.Product;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@ToString
@Getter
@EqualsAndHashCode
public class ProductLocationAssigned implements ProductEvent {
    private Product product;
}
