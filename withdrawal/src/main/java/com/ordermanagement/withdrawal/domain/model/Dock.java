package com.ordermanagement.withdrawal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dock {

    private Long id;
    private Integer number;
    private Integer x;
    private Integer y;
    private Integer length;
    private Integer width;
    private Boolean available;

    public Dock(Integer number, Integer x, Integer y, Integer length, Integer width) {
        this.number = number;
        this.x = x;
        this.y = y;
        this.length = length;
        this.width = width;
        this.available = true;
    }

    public void occupy() {
        if (!this.available) {
            throw new IllegalStateException("Le quai " + number + " est déjà occupé");
        }
        this.available = false;
    }

    public void release() {
        if (this.available) {
            throw new IllegalStateException("Le quai " + number + " est déjà disponible");
        }
        this.available = true;
    }

    public boolean isAvailable() {
        return this.available;
    }

    public boolean isValidNumber() {
        return this.number != null && this.number >= 1 && this.number <= 30;
    }

    public boolean hasValidDimensions() {
        return this.length != null && this.length > 0 
            && this.width != null && this.width > 0;
    }
}