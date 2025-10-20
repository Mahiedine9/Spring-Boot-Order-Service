package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class PickupTicketService {

    private final PickupTicketRepository ticketRepository;

    public Set<PickupTicket> listTickets() {
        return ticketRepository.get().getPickupTickets();
    }

    public PickupTicket getTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> PickupTicketException.notFoundWithTicketId(id));
    }

    public PickupTicket getTicketByBarcode(String barcode) {
        return ticketRepository.findByBarcode(barcode)
                .orElseThrow(() -> PickupTicketException.notFoundWithBarcode(barcode));
    }

    public PickupTicket getTicketByOrderId(Long orderId) {
        return ticketRepository.findByOrderId(orderId)
                .orElseThrow(() -> PickupTicketException.notFoundWithOrderId(orderId));
    }

    public void createTicket(PickupTicket ticket) {
        if (ticketRepository.findByBarcode(ticket.getBarcode()).isPresent()) {
            throw PickupTicketException.alreadyExistsWithBarcode(ticket.getBarcode());
        }

        PickupTicketCatalog current = ticketRepository.get();
        Set<PickupTicket> updated = new HashSet<>(current.getPickupTickets());
        updated.add(ticket);

        ticketRepository.save(PickupTicketCatalog.with(updated));
    }

    public void updateTicket(PickupTicket ticket) {
        PickupTicketCatalog current = ticketRepository.get();

        if (current.getPickupTickets().stream()
                .noneMatch(t -> Objects.equals(t.getId(), ticket.getId()))) {
            throw PickupTicketException.notFoundWithTicketId(ticket.getId());
        }

        Set<PickupTicket> updated = current.getPickupTickets().stream()
                .map(existing -> Objects.equals(existing.getId(), ticket.getId()) ? ticket : existing)
                .collect(Collectors.toSet());

        ticketRepository.save(PickupTicketCatalog.with(updated));
    }
}