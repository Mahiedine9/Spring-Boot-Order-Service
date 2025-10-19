package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Builder
public class ReadyOrder {
   
    private Long orderId;
    private BigDecimal totalAmount;
    private LocalDateTime readyAt;
    private String status;
    private Integer dockNumber;
    private Long customerUserId;
    private LocalDateTime lastStatusChange;

    public void assignDock(Integer dockNumber) {
        this.dockNumber = dockNumber;
    }
    public boolean isWaitingAtDock() {
        return this.dockNumber != null && "WAITING_AT_DOCK".equals(this.status);
    }
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        this.lastStatusChange = LocalDateTime.now();
    }
    public boolean isReady() {
        return "READY".equals(this.status);
    }
    public boolean hasDockAssigned() {
        return this.dockNumber != null;
    }
}