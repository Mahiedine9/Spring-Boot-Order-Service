package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.infra.dao.OrderDao;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public static OrderDao toEntity(Order d) {
        return OrderDao.builder()
                .orderId(d.getOrderId())
                .totalAmount(d.getTotalAmount())
                .readyAt(d.getReadyAt())
                .status(d.getStatus().name())
                .dockNumber(d.getDockNumber())
                .customerUserId(d.getCustomerUserId())
                .lastStatusChange(d.getLastStatusChange())
                .build();
    }

    public static Order toDomain(OrderDao e) {
        return Order.builder()
                .orderId(e.getOrderId())
                .totalAmount(e.getTotalAmount())
                .readyAt(e.getReadyAt())
                .status(OrderStatus.from(e.getStatus()))
                .dockNumber(e.getDockNumber())
                .customerUserId(e.getCustomerUserId())
                .lastStatusChange(e.getLastStatusChange())
                .build();
    }

    public Set<Order> toDomainSet(Set<OrderDao> entities) {
        return entities.stream().map(OrderMapper::toDomain).collect(Collectors.toSet());
    }
}
