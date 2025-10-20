package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PickupTicket {
    private Long ticketId;
    private Long orderId;
    private Integer dockNumber;
    private String barcode;
    private String customerNoSnapshot;
    private String customerNameSnapshot;
    private LocalDateTime createdAt;
    private LocalDateTime endedAt;

    public boolean isCompleted() {
        return endedAt != null;
    }

    public void markAsCompleted() {
        this.endedAt = LocalDateTime.now();
    }
}