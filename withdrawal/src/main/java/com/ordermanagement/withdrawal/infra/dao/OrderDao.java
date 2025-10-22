package com.ordermanagement.withdrawal.infra.dao;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders", schema = "withdrawal_db")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDao {

    @Id
    @Column(name = "order_id", unique = true)
    private Long orderId;

    @Column(name = "order_number", unique = true, nullable = false)
    private Integer orderNumber;

    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;

    @Column(name = "ready_at")
    private LocalDateTime readyAt;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "dock_number")
    private Integer dockNumber;

    @Column(name = "customer_user_id", nullable = false)
    private Long customerUserId;

    @Column(name = "last_status_change", nullable = false)
    private LocalDateTime lastStatusChange;
}