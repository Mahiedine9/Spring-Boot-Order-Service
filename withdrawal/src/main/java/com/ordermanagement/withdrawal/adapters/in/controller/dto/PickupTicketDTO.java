package com.ordermanagement.withdrawal.adapters.in.controller.dto;

import java.time.LocalDateTime;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;

import lombok.Builder;

@Builder
public record PickupTicketDTO(
    Long id,
    Long orderId,
    Integer dockNumber,
    String barcode,
    String customerName,
    LocalDateTime createdAt
) {
    public static PickupTicketDTO fromDomain(PickupTicket ticket) {
        return PickupTicketDTO.builder()
            .id(ticket.getId())
            .orderId(ticket.getOrderId())
            .dockNumber(ticket.getDockNumber())
            .barcode(ticket.getBarcode())
            .customerName(ticket.getCustomerNameSnapshot())
            .createdAt(ticket.getCreatedAt())
            .build();
    }
}