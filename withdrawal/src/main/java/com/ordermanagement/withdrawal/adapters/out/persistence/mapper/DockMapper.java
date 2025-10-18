package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.DockEntity;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import org.springframework.stereotype.Component;

@Component
public class DockMapper {

//    public DeliveryDock toDomain(DockEntity entity) {
//        return DeliveryDock.builder()
//                .id(entity.getId())
//                .number(entity.getNumber())
//                .x(entity.getX())
//                .y(entity.getY())
//                .length(entity.getLength())
//                .width(entity.getWidth())
//                .available(entity.getAvailable())
//                .build();
//    }
//
//    public DockEntity toEntity(DeliveryDock domain) {
//        return new DockEntity(
//                domain.getId(),
//                domain.getNumber(),
//                domain.getX(),
//                domain.getY(),
//                domain.getLength(),
//                domain.getWidth(),
//                domain.getAvailable()
//        );
//    }
//
//    public void updateEntity(DeliveryDock domain, DockEntity entity) {
//        entity.setNumber(domain.getNumber());
//        entity.setX(domain.getX());
//        entity.setY(domain.getY());
//        entity.setLength(domain.getLength());
//        entity.setWidth(domain.getWidth());
//        entity.setAvailable(domain.getAvailable());
//    }
}