package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
public class InMemoryOrderRepository implements OrderRepository {

    private OrderCatalog orderCatalog = OrderCatalog.with(Set.of(
        Order.builder()
            .orderId(1L)
            .totalAmount(50.00)
            .readyAt(LocalDateTime.now())
            .status(OrderStatus.READY_TO_DELIVER)
            .dockNumber(null)
            .customerUserId(7L)
            .lastStatusChange(LocalDateTime.now())
            .build(),
        Order.builder()
            .orderId(2L)
            .totalAmount(50.00)
            .readyAt(LocalDateTime.now())
            .status(OrderStatus.PENDING)
            .dockNumber(null)
            .customerUserId(10L)
            .lastStatusChange(LocalDateTime.now())
            .build()
    ));

    @Override
    public Optional<Order> findById(Long id) {
        return orderCatalog.getOrders().stream()
                .filter(order -> order.getOrderId().equals(id))
                .findFirst();
    }

    @Override
    public OrderCatalog get() {
        return orderCatalog;
    }

    @Override
    public void save(OrderCatalog catalog) {
        orderCatalog = catalog;
    }

    @Override
    public Optional<Order> findOrderByCustomer(Long customerUserId) {
        return orderCatalog.getOrders().stream()
                .filter(order -> Objects.equals(order.getCustomerUserId(), customerUserId))
                .filter(order -> OrderStatus.READY_TO_DELIVER.equals(order.getStatus()))
                .findFirst();
    }
}