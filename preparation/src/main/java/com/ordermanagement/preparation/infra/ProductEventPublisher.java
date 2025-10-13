package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.domain.event.ProductEvent;
import com.ordermanagement.preparation.domain.event.ProductLocationAssigned;
import com.ordermanagement.preparation.domain.model.ProductCode;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "product.events";

    public void publish(ProductEvent event) {
        String key = getEventKey(event).toString(); // TODO : find a proper way to do this
        kafkaTemplate.send(TOPIC, key, event);
    }

    private ProductCode getEventKey(ProductEvent event) {
        return event.accept(ProductLocationAssigned::getProductCode);
    }
}
