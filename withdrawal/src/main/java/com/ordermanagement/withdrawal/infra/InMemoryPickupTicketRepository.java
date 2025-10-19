package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class InMemoryPickupTicketRepository implements PickupTicketRepository {

    private PickupTicketCatalog ticketCatalog = PickupTicketCatalog.EMPTY;

    @Override
    public Optional<PickupTicket> findById(Long id) {
        return ticketCatalog.getPickupTickets().stream()
                .filter(ticket -> ticket.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<PickupTicket> findByBarcode(String barcode) {
        return ticketCatalog.getPickupTickets().stream()
                .filter(ticket -> barcode.equals(ticket.getBarcode()))
                .findFirst();
    }

    @Override
    public Optional<PickupTicket> findByOrderId(Long orderId) {
        return ticketCatalog.getPickupTickets().stream()
                .filter(ticket -> orderId.equals(ticket.getOrderId()))
                .findFirst();
    }

    @Override
    public PickupTicketCatalog get() {
        return ticketCatalog;
    }

    @Override
    public void save(PickupTicketCatalog catalog) {
        ticketCatalog = catalog;
    }
}