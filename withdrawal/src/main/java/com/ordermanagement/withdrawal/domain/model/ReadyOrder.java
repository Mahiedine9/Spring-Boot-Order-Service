package com.ordermanagement.withdrawal.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadyOrder {
   
    private Long orderId;
    private BigDecimal totalAmount;
    private LocalDateTime readyAt;
    private String status;
    private Long dockId;
    private Long customerUserId;
    private LocalDateTime lastStatusChange;

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        this.lastStatusChange = LocalDateTime.now();
    }
   
    public void assignDock(Long dockId) {
        if (dockId == null) {
            throw new IllegalArgumentException("L'ID du quai ne peut pas être null");
        }
        this.dockId = dockId;
    }
   
    public boolean isReady() {
        return "READY".equals(this.status);
    }
   
    public boolean isWaitingAtDock() {
        return "WAITING_AT_DOCK".equals(this.status);
    }
   
    public boolean isDelivered() {
        return "DELIVERED".equals(this.status);
    }
   
    public boolean hasDockAssigned() {
        return this.dockId != null;
    }
}