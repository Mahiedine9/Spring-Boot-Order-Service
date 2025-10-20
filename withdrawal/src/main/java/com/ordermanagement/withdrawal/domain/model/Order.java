package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class Order {
    private Long orderId;
    private BigDecimal totalAmount;
    private LocalDateTime readyAt;
    private OrderStatus status;
    private Integer dockNumber;
    private Long customerUserId;
    private LocalDateTime lastStatusChange;

    public void assignDock(Integer dockNumber) {
        this.dockNumber = dockNumber;
    }

    public boolean isWaitingAtDock() {
        return this.dockNumber != null && status.isReadyToDeliver();
    }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        this.lastStatusChange = LocalDateTime.now();
    }

    public boolean hasDockAssigned() {
        return this.dockNumber != null;
    }
}