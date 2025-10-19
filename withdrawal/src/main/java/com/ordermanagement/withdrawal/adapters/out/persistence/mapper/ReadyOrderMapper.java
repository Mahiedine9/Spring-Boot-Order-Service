package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.ReadyOrderEntity;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import org.springframework.stereotype.Component;

@Component
public class ReadyOrderMapper {

    public ReadyOrder toDomain(ReadyOrderEntity entity) {
        return ReadyOrder.builder()
            .orderId(entity.getOrderId())
            .totalAmount(entity.getTotalAmount())
            .readyAt(entity.getReadyAt())
            .status(entity.getStatus())
            .dockNumber(entity.getDockNumber())
            .customerUserId(entity.getCustomerUserId())
            .lastStatusChange(entity.getLastStatusChange())
            .build();
    }

    public ReadyOrderEntity toEntity(ReadyOrder domain) {
        return ReadyOrderEntity.builder()
            .orderId(domain.getOrderId())
            .totalAmount(domain.getTotalAmount())
            .readyAt(domain.getReadyAt())
            .status(domain.getStatus())
            .dockNumber(domain.getDockNumber())
            .customerUserId(domain.getCustomerUserId())
            .lastStatusChange(domain.getLastStatusChange())
            .build();
    }

    public void updateEntity(ReadyOrder domain, ReadyOrderEntity entity) {
        entity.setTotalAmount(domain.getTotalAmount());
        entity.setReadyAt(domain.getReadyAt());
        entity.setStatus(domain.getStatus());
        entity.setDockNumber(domain.getDockNumber());
        entity.setCustomerUserId(domain.getCustomerUserId());
        entity.setLastStatusChange(domain.getLastStatusChange());
    }
}