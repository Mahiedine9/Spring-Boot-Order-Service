package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PickupTicket {
    private Long id;
    private Long orderId;
    private Long dockId;
    private String barcode;
    private String customerNoSnapshot;
    private String customerNameSnapshot;
    private LocalDateTime createdAt;
    private LocalDateTime endedAt;
}