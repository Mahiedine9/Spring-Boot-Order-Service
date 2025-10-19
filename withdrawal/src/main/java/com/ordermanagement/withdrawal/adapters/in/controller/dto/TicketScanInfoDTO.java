package com.ordermanagement.withdrawal.adapters.in.controller.dto;

import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;

import lombok.Builder;

@Builder
public record TicketScanInfoDTO(
    Long orderId,
    String status,
    String customerName,
    Integer dockNumber
) {
    public static TicketScanInfoDTO fromDomain(TicketScanInfo domain) {
        return TicketScanInfoDTO.builder()
            .orderId(domain.getOrderId())
            .status(domain.getOrderStatus())
            .customerName(domain.getCustomerName())
            .dockNumber(domain.getDockNumber())
            .build();
    }

}
