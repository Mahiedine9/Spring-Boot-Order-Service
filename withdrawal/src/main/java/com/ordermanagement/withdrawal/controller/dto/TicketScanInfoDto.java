package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;
import lombok.Builder;

@Builder
public record TicketScanInfoDto(
        Long orderId,
        String status,
        String customerName,
        Integer dockNumber
) {
    public static TicketScanInfoDto from(TicketScanInfo domain) {
        return TicketScanInfoDto.builder()
                .orderId(domain.getOrderId())
                .status(domain.getOrderStatus().toString())
                .customerName(domain.getCustomerName())
                .dockNumber(domain.getDockNumber())
                .build();
    }

}
