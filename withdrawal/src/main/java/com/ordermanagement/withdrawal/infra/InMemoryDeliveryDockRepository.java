package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class InMemoryDeliveryDockRepository implements DeliveryDockRepository {

    private DeliveryDockCatalog deliveryDockCatalog = DeliveryDockCatalog.EMPTY;

    @Override
    public void save(DeliveryDockCatalog catalog) {
        deliveryDockCatalog = catalog;
    }

    @Override
    public DeliveryDockCatalog get() {
        return deliveryDockCatalog;
    }

    @Override
    public Optional<DeliveryDock> findByNumber(Integer number) {
        return deliveryDockCatalog.getDeliveryDocks().stream()
                .filter(dock -> dock.getNumber().equals(number))
                .findFirst();
    }

    @Override
    public Optional<DeliveryDock> findAvailableDock() {
        return deliveryDockCatalog.getDeliveryDocks().stream()
                .filter(DeliveryDock::isAvailable)
                .findFirst();
    }
}
