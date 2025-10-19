package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.DeliveryCatalog;
import com.ordermanagement.withdrawal.domain.exception.DeliveryException;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.port.DeliveryRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public Set<Delivery> listDeliveries() {
        return deliveryRepository.get().getDeliveries();
    }

    public Delivery getDelivery(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> DeliveryException.notFound(id));
    }

    public void createDelivery(Delivery delivery) {
        DeliveryCatalog current = deliveryRepository.get();
        Set<Delivery> updated = new HashSet<>(current.getDeliveries());
        updated.add(delivery);

        deliveryRepository.save(DeliveryCatalog.with(updated));
    }

    public void updateDelivery(Delivery delivery) {
        DeliveryCatalog current = deliveryRepository.get();

        if (current.getDeliveries().stream()
                .noneMatch(d -> Objects.equals(d.getId(), delivery.getId()))) {
            throw DeliveryException.notFound(delivery.getId());
        }

        Set<Delivery> updated = current.getDeliveries().stream()
                .map(existing -> Objects.equals(existing.getId(), delivery.getId()) ? delivery : existing)
                .collect(Collectors.toSet());

        deliveryRepository.save(DeliveryCatalog.with(updated));
    }
}