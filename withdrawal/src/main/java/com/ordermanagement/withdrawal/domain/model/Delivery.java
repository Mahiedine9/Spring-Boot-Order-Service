package com.ordermanagement.withdrawal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    private Long id;
    private Long orderId;
    private Long dockId;
    private Long employeeId;
    private LocalDateTime deliveredAt;

    
    public Delivery(Long orderId, Long dockId, Long employeeId) {
        this.orderId = orderId;
        this.dockId = dockId;
        this.employeeId = employeeId;
        this.deliveredAt = null;
    }

    public void assignEmployee(Long employeeId) {
        if (employeeId == null) {
            throw new IllegalArgumentException("L'ID de l'employé ne peut pas être null");
        }
        if (this.isCompleted()) {
            throw new IllegalStateException("Impossible d'assigner un employé à une livraison déjà complétée");
        }
        this.employeeId = employeeId;
    }

    public void completeDelivery() {
        if (this.isCompleted()) {
            throw new IllegalStateException("Cette livraison est déjà complétée");
        }
        if (this.employeeId == null) {
            throw new IllegalStateException("Impossible de complèter une livraison sans employé assigné");
        }
        this.deliveredAt = LocalDateTime.now();
    }

    public boolean isCompleted() {
        return this.deliveredAt != null;
    }

    public boolean isAwaitingDelivery() {
        return this.deliveredAt == null;
    }

    public boolean hasEmployeeAssigned() {
        return this.employeeId != null;
    }

    public boolean canBeDelivered() {
        return this.hasEmployeeAssigned() && this.isAwaitingDelivery();
    }
}

