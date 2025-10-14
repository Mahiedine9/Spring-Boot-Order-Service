package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.domain.event.ProductEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "product.events";

    public void publish(ProductEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
