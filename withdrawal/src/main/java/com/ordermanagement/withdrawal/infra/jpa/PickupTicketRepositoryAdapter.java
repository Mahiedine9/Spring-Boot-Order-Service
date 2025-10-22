package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import com.ordermanagement.withdrawal.infra.dao.PickupTicketDao;
import com.ordermanagement.withdrawal.infra.mappers.PickupTicketMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PickupTicketRepositoryAdapter implements PickupTicketRepository {

    private final PickupTicketJpaRepository pickupTicketJpaRepository;

    @Override
    public Optional<PickupTicket> findById(Long id) {
        return pickupTicketJpaRepository.findById(id).map(PickupTicketMapper::toDomain);
    }

    @Override
    public Optional<PickupTicket> findByBarcode(String barcode) {
        return pickupTicketJpaRepository.findFirstByBarcode(barcode).map(PickupTicketMapper::toDomain);
    }

    @Override
    public Optional<PickupTicket> findByOrderId(Long orderId) {
        return pickupTicketJpaRepository.findByOrderId(orderId)
                .stream()
                .findFirst()
                .map(PickupTicketMapper::toDomain);
    }

    @Override
    public PickupTicketCatalog get() {
        Set<PickupTicket> tickets = pickupTicketJpaRepository.findAll()
                .stream()
                .map(PickupTicketMapper::toDomain)
                .collect(Collectors.toSet());
        return PickupTicketCatalog.with(tickets);
    }

    @Override
    public void save(PickupTicketCatalog catalog) {
        Set<PickupTicketDao> entities = catalog.getPickupTickets()
                .stream()
                .map(PickupTicketMapper::toEntity)
                .collect(Collectors.toSet());
        pickupTicketJpaRepository.saveAll(entities);
    }
}
