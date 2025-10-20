package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
public class PickupTicketService {

    private final PickupTicketRepository pickupTicketRepository;

    public Set<PickupTicket> listTickets() {
        return pickupTicketRepository.get().getPickupTickets();
    }

    public PickupTicket getTicket(Long id) {
        return pickupTicketRepository.findById(id)
                .orElseThrow(() -> PickupTicketException.notFoundWithTicketId(id));
    }

    public PickupTicket getTicketByBarcode(String barcode) {
        return pickupTicketRepository.findByBarcode(barcode)
                .orElseThrow(() -> PickupTicketException.notFoundWithBarcode(barcode));
    }

    public void createTicket(PickupTicket ticket) {
        if (pickupTicketRepository.findByBarcode(ticket.getBarcode()).isPresent()) {
            throw PickupTicketException.alreadyExistsWithBarcode(ticket.getBarcode());
        }

        PickupTicketCatalog pickupTicketCatalog = pickupTicketRepository.get();

        Set<PickupTicket> updated = Stream.concat(
                        pickupTicketCatalog.getPickupTickets().stream(),
                        Stream.of(ticket))
                .collect(Collectors.toSet());

        pickupTicketRepository.save(PickupTicketCatalog.with(updated));
    }

    public void updateTicket(PickupTicket ticket) {
        PickupTicketCatalog current = pickupTicketRepository.get();

        if (current.getPickupTickets().stream()
                .noneMatch(t -> Objects.equals(t.getTicketId(), ticket.getTicketId()))) {
            throw PickupTicketException.notFoundWithTicketId(ticket.getTicketId());
        }

        Set<PickupTicket> updated = current.getPickupTickets().stream()
                .map(existing -> Objects.equals(existing.getTicketId(), ticket.getTicketId()) ? ticket : existing)
                .collect(Collectors.toSet());

        pickupTicketRepository.save(PickupTicketCatalog.with(updated));
    }
}