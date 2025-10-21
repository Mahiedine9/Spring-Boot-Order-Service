package com.ordermanagement.preparation.domain.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@EqualsAndHashCode
public class Order {
    private final OrderNumber orderNumber;
    private final List<Product> products;
    private OrderStatus status;
    private LockerNumber lockerNumber;
}
