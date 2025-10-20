package com.ordermanagement.withdrawal.component;

import com.ordermanagement.withdrawal.domain.model.Order;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Collections;
import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class OrderCatalog {

    private final Set<Order> orders;

    public static final OrderCatalog EMPTY = OrderCatalog.with(Collections.emptySet());
}