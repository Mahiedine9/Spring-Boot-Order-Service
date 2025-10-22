package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
public class InMemoryDeliveryDockRepository implements DeliveryDockRepository {

    private DeliveryDockCatalog deliveryDockCatalog = DeliveryDockCatalog.with(Set.of(
        DeliveryDock.builder()
            .number(1)
            .size(Size.of(15, 15))
            .coordinate(Coordinate.of(10, 20))
            .isAvailable(false)
            .build(),
        DeliveryDock.builder()
            .number(2)
            .size(Size.of(15, 15))
            .coordinate(Coordinate.of(25, 35))
            .isAvailable(true)
            .build()
    ));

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
