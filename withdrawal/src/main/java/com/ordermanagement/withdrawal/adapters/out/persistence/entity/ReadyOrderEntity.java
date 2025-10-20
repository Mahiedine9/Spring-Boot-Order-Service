package com.ordermanagement.withdrawal.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ready_order")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadyOrderEntity {
   
    @Id
    @Column(name = "order_id")
    private Long orderId;
   
    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;
   
    @Column(name = "ready_at", nullable = false)
    private LocalDateTime readyAt;
   
    @Column(name = "status", nullable = false)
    private String status;
   
    @Column(name = "dock_number")
    private Integer dockNumber;
   
    @Column(name = "last_status_change", nullable = false)
    private LocalDateTime lastStatusChange;
   
    @Column(name = "customer_user_id", nullable = false)
    private Long customerUserId;
}