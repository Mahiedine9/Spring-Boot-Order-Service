package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.domain.event.OrderReadyEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;

@RequiredArgsConstructor
public class OrderReadyEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "orders.events";

    public void publish(OrderReadyEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
