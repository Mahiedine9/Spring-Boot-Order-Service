package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record PickupTicketDto(
        Long ticketId,
        Long orderId,
        Integer dockNumber,
        String barcode,
        String customerNo,
        String customerName,
        LocalDateTime createdAt,
        LocalDateTime endedAt
) {

    public static PickupTicketDto from(PickupTicket ticket) {
        if (ticket == null) return null;
        return PickupTicketDto.builder()
                .ticketId(ticket.getTicketId())
                .orderId(ticket.getOrderId())
                .dockNumber(ticket.getDockNumber())
                .barcode(ticket.getBarcode())
                .customerNo(ticket.getCustomerNoSnapshot())
                .customerName(ticket.getCustomerNameSnapshot())
                .createdAt(ticket.getCreatedAt())
                .endedAt(ticket.getEndedAt())
                .build();
    }
}
