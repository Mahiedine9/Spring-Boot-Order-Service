package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryDock {
    private Integer number;
    private Coordinate coordinate;
    private Size size;
    private boolean isAvailable;

    public void occupy() {
        this.isAvailable = false;
    }
    public void release() {
        this.isAvailable = true;
    }
    public boolean isAvailable() {
        return this.isAvailable;
    }
}