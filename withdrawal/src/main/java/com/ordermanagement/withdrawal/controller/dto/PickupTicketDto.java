package com.ordermanagement.withdrawal.controller.dto;

import java.time.LocalDateTime;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;

import lombok.Builder;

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
            .id(ticket.getId())
            .orderId(ticket.getOrderId())
            .dockNumber(ticket.getDockNumber())
            .barcode(ticket.getBarcode())
            .customerName(ticket.getCustomerNameSnapshot())
            .createdAt(ticket.getCreatedAt())
            .build();
    }
}