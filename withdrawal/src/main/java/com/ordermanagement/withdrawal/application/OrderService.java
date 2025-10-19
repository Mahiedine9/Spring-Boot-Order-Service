package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.exception.ReadyOrderException;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import lombok.RequiredArgsConstructor;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Set<ReadyOrder> listOrders() {
        return orderRepository.get().getReadyOrders();
    }

    public ReadyOrder getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> ReadyOrderException.notFound(orderId));
    }

    public ReadyOrder findReadyOrderByCustomerUserId(Long customerUserId) {
        return orderRepository.findReadyOrderByCustomerUserId(customerUserId)
                .orElseThrow(() -> ReadyOrderException.noOrderForCustomer(customerUserId.toString()));
    }

    public void updateOrder(ReadyOrder order) {
        OrderCatalog current = orderRepository.get();

        if (current.getReadyOrders().stream()
                .noneMatch(o -> Objects.equals(o.getOrderId(), order.getOrderId()))) {
            throw ReadyOrderException.notFound(order.getOrderId());
        }

        Set<ReadyOrder> updated = current.getReadyOrders().stream()
                .map(existing -> Objects.equals(existing.getOrderId(), order.getOrderId()) ? order : existing)
                .collect(Collectors.toSet());

        orderRepository.save(OrderCatalog.with(updated));
    }

    public void assignDockToOrder(Long orderId, Integer dockNumber) {
        ReadyOrder order = getOrder(orderId);
        order.assignDock(dockNumber);
        updateOrder(order);
    }

    public Set<ReadyOrder> listOrdersWaitingAtDock() {
        return orderRepository.get().getReadyOrders().stream()
                .filter(ReadyOrder::isWaitingAtDock)
                .collect(Collectors.toSet());
    }
}