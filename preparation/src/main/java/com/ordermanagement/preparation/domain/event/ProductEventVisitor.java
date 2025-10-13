package com.ordermanagement.preparation.domain.event;

public interface ProductEventVisitor<T> {
    T apply(ProductLocationAssigned event);
}

