package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Delivery {
    private Long id;
    private Long orderId;
    private Long dockId;
    private Long employeeId;
    private LocalDateTime deliveredAt;
}

