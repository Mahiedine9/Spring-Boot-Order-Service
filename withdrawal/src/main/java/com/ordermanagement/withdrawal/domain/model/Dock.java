package com.ordermanagement.withdrawal.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "docks")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(value = 1)
    @Max(value = 30)
    @Column(name = "number", nullable = false, unique = true)
    private Integer number;

    @NotNull
    @Column(name = "x", nullable = false)
    private Integer x;

    @NotNull
    @Column(name = "y", nullable = false)
    private Integer y;

    @NotNull
    @Min(value = 1)
    @Column(name = "length", nullable = false)
    private Integer length;

    @NotNull
    @Min(value = 1)
    @Column(name = "width", nullable = false)
    private Integer width;

    @Column(name = "available", nullable = false)
    private Boolean available = true;

    
    public Dock(Integer number, Integer x, Integer y, Integer length, Integer width) {
        this.number = number;
        this.x = x;
        this.y = y;
        this.length = length;
        this.width = width;
        this.available = true;
    }

    
    public void occupy() {
        this.available = false;
    }

    
    public void release() {
        this.available = true;
    }

   
    public boolean isAvailable() {
        return this.available;
    }


    public boolean isValidNumber() {
        return this.number != null && this.number >= 1 && this.number <= 30;
    }
}