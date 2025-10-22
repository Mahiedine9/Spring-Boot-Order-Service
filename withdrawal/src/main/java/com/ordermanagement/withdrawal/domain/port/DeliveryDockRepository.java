package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;

import java.util.Optional;

public interface DeliveryDockRepository {

    Optional<DeliveryDock> findAvailableDock();

    Optional<DeliveryDock> findByNumber(Integer number);

    DeliveryDockCatalog get();

    void save(DeliveryDockCatalog catalog);

}