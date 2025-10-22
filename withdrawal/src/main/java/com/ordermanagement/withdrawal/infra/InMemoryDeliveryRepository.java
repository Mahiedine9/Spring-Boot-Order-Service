package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.DeliveryCatalog;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.port.DeliveryRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class InMemoryDeliveryRepository implements DeliveryRepository {

    private DeliveryCatalog deliveryCatalog = DeliveryCatalog.EMPTY;

    @Override
    public Optional<Delivery> findById(Long id) {
        return deliveryCatalog.getDeliveries().stream()
                .filter(delivery -> delivery.getId().equals(id))
                .findFirst();
    }

    @Override
    public DeliveryCatalog get() {
        return deliveryCatalog;
    }

    @Override
    public void save(DeliveryCatalog catalog) {
        deliveryCatalog = catalog;
    }
}