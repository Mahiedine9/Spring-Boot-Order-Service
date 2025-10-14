package com.ordermanagement.withdrawal.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    public PickupTicket(Long orderId, Long dockId, String barcode, String customerNoSnapshot, String customerNameSnapshot) {
        this.orderId = orderId;
        this.dockId = dockId;
        this.barcode = barcode;
        this.customerNoSnapshot = customerNoSnapshot;
        this.customerNameSnapshot = customerNameSnapshot;
        this.createdAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return endedAt == null;
    }

    public void complete() {
        if (this.endedAt != null) {
            throw new IllegalStateException("Le ticket est déjà terminé");
        }
        this.endedAt = LocalDateTime.now();
    }

    public boolean isCompleted() {
        return endedAt != null;
    }
}