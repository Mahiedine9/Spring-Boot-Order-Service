package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderNumber;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.infra.dao.OrderDao;

public class OrderDaoMapper {

    public OrderDao toDao(Order order) {
        return OrderDao.builder()
                .orderId(order.getOrderId())
                .orderNumber(order.getOrderNumber().getValue())
                .totalAmount(order.getTotalAmount())
                .readyAt(order.getReadyAt())
                .status(order.getStatus().name())
                .dockNumber(order.getDockNumber())
                .customerUserId(order.getCustomerUserId())
                .lastStatusChange(order.getLastStatusChange())
                .build();
    }

    public Order toDomain(OrderDao orderDao) {
        return Order.builder()
                .orderId(orderDao.getOrderId())
                .orderNumber(OrderNumber.from(orderDao.getOrderNumber()))
                .totalAmount(orderDao.getTotalAmount())
                .readyAt(orderDao.getReadyAt())
                .status(OrderStatus.from(orderDao.getStatus()))
                .dockNumber(orderDao.getDockNumber())
                .customerUserId(orderDao.getCustomerUserId())
                .lastStatusChange(orderDao.getLastStatusChange())
                .build();
    }
}
