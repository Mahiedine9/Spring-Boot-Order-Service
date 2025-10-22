package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.domain.event.OrderDeliveredEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

@Slf4j
@RequiredArgsConstructor
public class OrderDeliveredEventListener {

    @KafkaListener(
            topics = "orders.delivered.events",
            groupId = "preparation-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleOrderDelivered(OrderDeliveredEvent event) {
        log.info("Order has been delivered" + event.getOrderNumber().toString());
    }
}
