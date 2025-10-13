package com.ordermanagement.preparation.domain.event;

public interface ProductEvent {
    <T> T accept(ProductEventVisitor<T> visitor);
}
