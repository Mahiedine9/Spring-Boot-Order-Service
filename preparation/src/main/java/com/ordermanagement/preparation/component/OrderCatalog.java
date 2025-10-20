package com.ordermanagement.preparation.component;

import com.ordermanagement.preparation.domain.model.Order;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.Set;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class OrderCatalog {
    private final Set<Order> orders;
}
