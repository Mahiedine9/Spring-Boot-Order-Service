package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@Builder
public class TicketScanInfo {
    private final Long orderId;
    private final OrderStatus orderStatus;
    private final String customerName;
    private final Integer dockNumber;
}