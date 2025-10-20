package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record PickupTicketDto(
        Long id,
        Long orderId,
        Integer dockNumber,
        String barcode,
        String customerName,
        LocalDateTime createdAt
) {
    public static PickupTicketDto from(PickupTicket ticket) {
        return PickupTicketDto.builder()
                .id(ticket.getTicketId())
                .orderId(ticket.getOrderId())
                .dockNumber(ticket.getDockNumber())
                .barcode(ticket.getBarcode())
                .customerName(ticket.getCustomerNameSnapshot())
                .createdAt(ticket.getCreatedAt())
                .build();
    }
}