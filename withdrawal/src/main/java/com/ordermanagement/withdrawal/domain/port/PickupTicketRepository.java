package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;

import java.util.Optional;

public interface PickupTicketRepository {

    Optional<PickupTicket> findById(Long id);

    Optional<PickupTicket> findByBarcode(String barcode);

    Optional<PickupTicket> findByOrderId(Long orderId);

    PickupTicketCatalog get();

    void save(PickupTicketCatalog catalog);
}