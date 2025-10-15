package com.ordermanagement.withdrawal.component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import com.ordermanagement.withdrawal.domain.model.ReadyOrder;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class OrderCatalog {

    private final Set<ReadyOrder> readyOrders;

    public static final OrderCatalog EMPTY = OrderCatalog.with(Collections.emptySet());
}