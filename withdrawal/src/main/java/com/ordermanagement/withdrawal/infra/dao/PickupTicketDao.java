package com.ordermanagement.withdrawal.infra.dao;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pickup_tickets", schema = "withdrawal_db")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PickupTicketDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id", unique = true)
    private Long ticketId;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "dock_number")
    private Integer dockNumber;

    @Column(name = "barcode", nullable = false, unique = true)
    private String barcode;

    @Column(name = "customer_no_snapshot")
    private String customerNoSnapshot;

    @Column(name = "customer_name_snapshot")
    private String customerNameSnapshot;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;
}
