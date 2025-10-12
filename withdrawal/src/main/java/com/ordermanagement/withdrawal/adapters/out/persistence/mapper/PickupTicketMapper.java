package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.PickupTicketEntity;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import org.springframework.stereotype.Component;

@Component
public class PickupTicketMapper {

    public PickupTicket toDomain(PickupTicketEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return PickupTicket.builder()
            .id(entity.getId())
            .orderId(entity.getOrderId())
            .dockId(entity.getDockId())
            .barcode(entity.getBarcode())
            .customerNoSnapshot(entity.getCustomerNoSnapshot())
            .customerNameSnapshot(entity.getCustomerNameSnapshot())
            .createdAt(entity.getCreatedAt())
            .endedAt(entity.getEndedAt())
            .build();
    }

    public PickupTicketEntity toEntity(PickupTicket domain) {
        if (domain == null) {
            return null;
        }
        
        return PickupTicketEntity.builder()
            .id(domain.getId())
            .orderId(domain.getOrderId())
            .dockId(domain.getDockId())
            .barcode(domain.getBarcode())
            .customerNoSnapshot(domain.getCustomerNoSnapshot())
            .customerNameSnapshot(domain.getCustomerNameSnapshot())
            .createdAt(domain.getCreatedAt())
            .endedAt(domain.getEndedAt())
            .build();
    }

    public void updateEntity(PickupTicket domain, PickupTicketEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        
        entity.setOrderId(domain.getOrderId());
        entity.setDockId(domain.getDockId());
        entity.setBarcode(domain.getBarcode());
        entity.setCustomerNoSnapshot(domain.getCustomerNoSnapshot());
        entity.setCustomerNameSnapshot(domain.getCustomerNameSnapshot());
        entity.setEndedAt(domain.getEndedAt());
    }
}