package com.ordermanagement.withdrawal;

import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryDockRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
    @Bean
    public DeliveryDockService deliveryDockService(DeliveryDockRepository deliveryDockRepository) {
        return new DeliveryDockService(deliveryDockRepository);
    }

    @Bean
    public DeliveryDockRepository deliveryDockRepository() {
        return new InMemoryDeliveryDockRepository();
    }
}
