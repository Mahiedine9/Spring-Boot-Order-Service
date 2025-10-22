package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.event.OrderReadyEvent;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;

@RequiredArgsConstructor
public class OrderReadyEventListener {

    private final OrderRepository orderRepository;

    @KafkaListener(
            topics = "orders.events",
            groupId = "withdrawal-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleOrderReadyEvent(OrderReadyEvent event) {
        OrderCatalog catalog = orderRepository.get();

        catalog.getOrders().stream()
                .filter(order -> order.getOrderNumber().getValue().equals(event.getOrderNumber()))
                .findFirst()
                .ifPresent(order -> {
                    order.setStatus(OrderStatus.READY_TO_DELIVER);
                    orderRepository.save(catalog);
                });
    }
}