package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.infra.dao.DeliveryDockEntity;
import com.ordermanagement.withdrawal.infra.mappers.DeliveryDockMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class DeliveryDockRepositoryAdapter implements DeliveryDockRepository {

    private final DeliveryDockJpaRepository jpa;
    private final DeliveryDockMapper DeliveryDockDaoMapper;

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

    @Override
    public DeliveryDockCatalog get() {
        Set<DeliveryDock> docks = jpa.findAll()
                .stream()
                .map(DeliveryDockMapper::toDomain)
                .collect(Collectors.toSet());
        return DeliveryDockCatalog.with(docks);
    }

    @Override
    public void save(DeliveryDockCatalog catalog) {
        Set<DeliveryDockEntity> entities = catalog.getDeliveryDocks()
                .stream()
                .map(DeliveryDockMapper::toEntity)
                .collect(Collectors.toSet());
        jpa.saveAll(entities);
    }
}