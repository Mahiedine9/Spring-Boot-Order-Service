package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.component.DeliveryCatalog;
import com.ordermanagement.withdrawal.domain.model.Delivery;

import java.util.Optional;

public interface DeliveryRepository {

    Optional<Delivery> findById(Long id);

    DeliveryCatalog get();

    void save(DeliveryCatalog catalog);
}