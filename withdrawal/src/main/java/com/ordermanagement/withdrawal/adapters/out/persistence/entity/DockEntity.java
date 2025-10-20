package com.ordermanagement.withdrawal.adapters.out.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "dock", uniqueConstraints = {
    @UniqueConstraint(name = "uk_dock_number", columnNames = {"number"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DockEntity {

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

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable = true;
}