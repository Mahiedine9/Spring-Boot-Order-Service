package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.ReadyOrderEntity;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import org.springframework.stereotype.Component;

@Component
public class ReadyOrderMapper {

    public ReadyOrder toDomain(ReadyOrderEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return ReadyOrder.builder()
            .orderId(entity.getOrderId())
            .totalAmount(entity.getTotalAmount())
            .readyAt(entity.getReadyAt())
            .status(entity.getStatus())
            .dockId(entity.getDockId())
            .customerUserId(entity.getCustomerUserId())
            .lastStatusChange(entity.getLastStatusChange())
            .build();
    }

    public ReadyOrderEntity toEntity(ReadyOrder domain) {
        if (domain == null) {
            return null;
        }
        
        return ReadyOrderEntity.builder()
            .orderId(domain.getOrderId())
            .totalAmount(domain.getTotalAmount())
            .readyAt(domain.getReadyAt())
            .status(domain.getStatus())
            .dockId(domain.getDockId())
            .customerUserId(domain.getCustomerUserId())
            .lastStatusChange(domain.getLastStatusChange())
            .build();
    }

    public void updateEntity(ReadyOrder domain, ReadyOrderEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        
        entity.setTotalAmount(domain.getTotalAmount());
        entity.setReadyAt(domain.getReadyAt());
        entity.setStatus(domain.getStatus());
        entity.setDockId(domain.getDockId());
        entity.setCustomerUserId(domain.getCustomerUserId());
        entity.setLastStatusChange(domain.getLastStatusChange());
    }
}