package com.ordermanagement.withdrawal.component;

import com.ordermanagement.withdrawal.domain.model.Delivery;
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
public class DeliveryCatalog {

    private final Set<Delivery> deliveries;

    public static final DeliveryCatalog EMPTY = DeliveryCatalog.with(Collections.emptySet());
}