package com.ordermanagement.withdrawal.infra.dao;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_docks", schema = "withdrawal_db")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DeliveryDockDao {

    @Id
    @Column(name = "number", unique = true)
    private Integer number;

    @Column(name = "x", nullable = false)
    private Integer x;

    @Column(name = "y", nullable = false)
    private Integer y;

    @Column(name = "width", nullable = false)
    private Integer width;

    @Column(name = "length", nullable = false)
    private Integer length;

    @Column(name = "available", nullable = false)
    private boolean available;
}