package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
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
public class ReadyOrderDto {
    private Long orderId;
    private Long customerUserId;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private Integer dockNumber;
    private LocalDateTime readyAt;
    private LocalDateTime lastStatusChange;

    public static ReadyOrderDto from(Order order) {
        return ReadyOrderDto.builder()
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