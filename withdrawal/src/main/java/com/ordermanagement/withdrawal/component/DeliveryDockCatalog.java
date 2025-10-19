package com.ordermanagement.withdrawal.component;

import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.Collections;
import java.util.Set;

@Getter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class DeliveryDockCatalog {

    private final Set<DeliveryDock> deliveryDocks;

    public static final DeliveryDockCatalog EMPTY = DeliveryDockCatalog.with(Collections.emptySet());
}
