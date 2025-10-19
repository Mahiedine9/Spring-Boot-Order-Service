package com.ordermanagement.withdrawal.adapters.in.controller.dto;

import com.ordermanagement.withdrawal.domain.model.ReadyOrder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReadyOrderDTO {

    private Long orderId;
    private Long customerUserId;
    private BigDecimal totalAmount;
    private String status;
    private Integer dockNumber;
    private LocalDateTime readyAt;
    private LocalDateTime lastStatusChange;

    public static ReadyOrderDTO fromDomain(ReadyOrder order) {
        return ReadyOrderDTO.builder()
                .orderId(order.getOrderId())
                .customerUserId(order.getCustomerUserId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .dockNumber(order.getDockNumber())
                .readyAt(order.getReadyAt())
                .lastStatusChange(order.getLastStatusChange())
                .build();
    }
}