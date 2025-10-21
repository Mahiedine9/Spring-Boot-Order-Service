package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import com.ordermanagement.withdrawal.infra.dao.DeliveryDockEntity;

import java.util.Set;
import java.util.stream.Collectors;

public final class DeliveryDockMapper {
    private DeliveryDockMapper() {}

    public static DeliveryDockEntity toEntity(DeliveryDock d) {
        return DeliveryDockEntity.builder()
                .number(d.getNumber())
                .x(d.getCoordinate().x())
                .y(d.getCoordinate().y())
                .width(d.getSize().width())
                .length(d.getSize().length())
                .available(d.isAvailable())
                .build();
    }

    public static DeliveryDock toDomain(DeliveryDockEntity e) {
        return DeliveryDock.builder()
                .number(e.getNumber())
                .coordinate(Coordinate.of(e.getX(), e.getY()))
                .size(Size.of(e.getWidth(), e.getLength()))
                .isAvailable(e.isAvailable())
                .build();
    }

    public static Set<DeliveryDock> toDomainSet(Set<DeliveryDockEntity> entities) {
        return entities.stream().map(DeliveryDockMapper::toDomain).collect(Collectors.toSet());
    }
}