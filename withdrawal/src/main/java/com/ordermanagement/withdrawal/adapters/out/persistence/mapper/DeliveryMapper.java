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
        
        return new Delivery(
            entity.getId(),
            entity.getOrderId(),
            entity.getDockId(),
            entity.getEmployeeId(),
            entity.getDeliveredAt()
        );
    }

    public DeliveryEntity toEntity(Delivery domain) {
        if (domain == null) {
            return null;
        }
        
        return new DeliveryEntity(
            domain.getId(),
            domain.getOrderId(),
            domain.getDockId(),
            domain.getEmployeeId(),
            domain.getDeliveredAt()
        );
    }

    public void updateEntity(Delivery domain, DeliveryEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        
        entity.setOrderId(domain.getOrderId());
        entity.setDockId(domain.getDockId());
        entity.setEmployeeId(domain.getEmployeeId());
        entity.setDeliveredAt(domain.getDeliveredAt());
    }
}

