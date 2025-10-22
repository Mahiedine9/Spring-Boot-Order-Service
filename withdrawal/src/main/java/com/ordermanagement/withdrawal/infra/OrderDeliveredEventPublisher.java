package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.domain.event.OrderReadyEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;

@RequiredArgsConstructor
public class OrderDeliveredEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "orders.events";

    public void publish(OrderReadyEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
