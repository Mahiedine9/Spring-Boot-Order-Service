package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ReadyOrder {
   
    private Long orderId;
    private BigDecimal totalAmount;
    private LocalDateTime readyAt;
    private String status;
    private Long dockId;
    private Long customerUserId;
    private LocalDateTime lastStatusChange;
}