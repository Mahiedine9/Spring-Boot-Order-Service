package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.infra.dao.DeliveryDockDao;
import com.ordermanagement.withdrawal.infra.mappers.DeliveryDockMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class DeliveryDockRepositoryAdapter implements DeliveryDockRepository {

    private final DeliveryDockJpaRepository deliveryDockJpaRepository;

    @Override
    public DeliveryDockCatalog get() {
        Set<DeliveryDock> docks = deliveryDockJpaRepository.findAll().stream()
                .map(DeliveryDockMapper::toDomain)
                .collect(Collectors.toSet());
        return DeliveryDockCatalog.with(docks);
    }

    @Override
    public void save(DeliveryDockCatalog catalog) {
        Set<DeliveryDockDao> entities = catalog.getDeliveryDocks().stream()
                .map(DeliveryDockMapper::toEntity)
                .collect(Collectors.toSet());
        deliveryDockJpaRepository.deleteAll();
        deliveryDockJpaRepository.saveAll(entities);
    }

    @Override
    public Optional<DeliveryDock> findAvailableDock() {
        return deliveryDockJpaRepository.findFirstByAvailableTrue().map(DeliveryDockMapper::toDomain);
    }

    @Override
    public Optional<DeliveryDock> findByNumber(Integer number) {
        return deliveryDockJpaRepository.findById(number).map(DeliveryDockMapper::toDomain);
    }
}
