package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import com.ordermanagement.withdrawal.infra.dao.DeliveryDockDao;

import java.util.Set;
import java.util.stream.Collectors;

public final class DeliveryDockMapper {
    private DeliveryDockMapper() {}

    public static DeliveryDockDao toEntity(DeliveryDock d) {
        if (d.getCoordinate() == null || d.getSize() == null) {
            throw new IllegalArgumentException("Coordinate and Size must not be null");
        }
        return DeliveryDockDao.builder()
                .number(d.getNumber())
                .x((int) d.getCoordinate().getX())
                .y((int) d.getCoordinate().getY())
                .width((int) d.getSize().getWidth())
                .length((int) d.getSize().getLength())
                .available(d.isAvailable())
                .build();
    }

    public static DeliveryDock toDomain(DeliveryDockDao e) {
        return DeliveryDock.builder()
                .number(e.getNumber())
                .coordinate(Coordinate.of(e.getX(), e.getY()))
                .size(Size.of(e.getWidth(), e.getLength()))
                .isAvailable(e.isAvailable())
                .build();
    }

    public static Set<DeliveryDock> toDomainSet(Set<DeliveryDockDao> entities) {
        return entities.stream().map(DeliveryDockMapper::toDomain).collect(Collectors.toSet());
    }
}