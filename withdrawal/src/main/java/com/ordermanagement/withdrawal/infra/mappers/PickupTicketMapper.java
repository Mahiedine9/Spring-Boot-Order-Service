package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.infra.dao.PickupTicketDao;

public class PickupTicketMapper {

    public static PickupTicketDao toEntity(PickupTicket d) {
        if (d == null) return null;
        return PickupTicketDao.builder()
                .ticketId(d.getTicketId())
                .orderId(d.getOrderId())
                .dockNumber(d.getDockNumber())
                .barcode(d.getBarcode())
                .customerNoSnapshot(d.getCustomerNoSnapshot())
                .customerNameSnapshot(d.getCustomerNameSnapshot())
                .createdAt(d.getCreatedAt())
                .endedAt(d.getEndedAt())
                .build();
    }

    public static PickupTicket toDomain(PickupTicketDao e) {
        if (e == null) return null;
        return PickupTicket.builder()
                .ticketId(e.getTicketId())
                .orderId(e.getOrderId())
                .dockNumber(e.getDockNumber())
                .barcode(e.getBarcode())
                .customerNoSnapshot(e.getCustomerNoSnapshot())
                .customerNameSnapshot(e.getCustomerNameSnapshot())
                .createdAt(e.getCreatedAt())
                .endedAt(e.getEndedAt())
                .build();
    }
}

