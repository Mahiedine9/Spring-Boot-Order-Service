package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.DeliveryEntity;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import org.springframework.stereotype.Component;

@Component
public class DeliveryMapper {

    public Delivery toDomain(DeliveryEntity entity) {
        if (entity == null) {
            return null;
        }

        return Delivery.builder()
                .id(entity.getId())
                .orderId(entity.getOrderId())
                .dockId(entity.getDockId())
                .employeeId(entity.getEmployeeId())
                .deliveredAt(entity.getDeliveredAt())
                .build();
    }

    public DeliveryEntity toEntity(Delivery domain) {
        return new DeliveryEntity(
            domain.getId(),
            domain.getOrderId(),
            domain.getDockId(),
            domain.getEmployeeId(),
            domain.getDeliveredAt()
        );
    }

    public void updateEntity(Delivery domain, DeliveryEntity entity) {
        entity.setOrderId(domain.getOrderId());
        entity.setDockId(domain.getDockId());
        entity.setEmployeeId(domain.getEmployeeId());
        entity.setDeliveredAt(domain.getDeliveredAt());
    }
}

