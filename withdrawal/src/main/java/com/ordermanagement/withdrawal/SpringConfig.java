package com.ordermanagement.withdrawal;

import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryDockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryOrderRepository;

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

    @Bean
    public OrderRepository orderRepository() {
        return new InMemoryOrderRepository();
    }

    @Bean
    public OrderService orderService(OrderRepository orderRepository) {
        return new OrderService(orderRepository);
    }
}
