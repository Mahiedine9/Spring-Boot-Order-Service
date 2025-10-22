package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.exception.OrderException;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final PickupTicketRepository pickupTicketRepository;

    public Set<Order> listOrders() {
        return orderRepository.get().getOrders();
    }

    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> OrderException.notFound(orderId));
    }

    public Order findOrderByCustomerId(Long customerUserId) {
        return orderRepository.findOrderByCustomer(customerUserId)
                .orElseThrow(() -> OrderException.noOrderForCustomer(customerUserId.toString()));
    }

    public void updateOrder(Order order) {
        OrderCatalog current = orderRepository.get();

        if (current.getOrders().stream()
                .noneMatch(o -> Objects.equals(o.getOrderId(), order.getOrderId()))) {
            throw OrderException.notFound(order.getOrderId());
        }

        Set<Order> updated = current.getOrders().stream()
                .map(existing -> Objects.equals(existing.getOrderId(), order.getOrderId()) ? order : existing)
                .collect(Collectors.toSet());

        orderRepository.save(OrderCatalog.with(updated));
    }

    public void assignDockToOrder(Long orderId, Integer dockNumber) {
        Order order = getOrder(orderId);
        order.assignDock(dockNumber);
        updateOrder(order);

        pickupTicketRepository.findByOrderId(orderId).ifPresent(ticket -> {
            ticket.setDockNumber(dockNumber);
            pickupTicketRepository.save(PickupTicketCatalog.with(Set.of(ticket)));
        });
    }

    public Set<Order> listOrdersWaitingAtDock() {
        return orderRepository.get().getOrders().stream()
                .filter(Order::isReadyToDeliver)
                .collect(Collectors.toSet());
    }
}