package com.ordermanagement.withdrawal;

import com.ordermanagement.withdrawal.application.CheckInService;
import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.application.DeliveryService;
import com.ordermanagement.withdrawal.application.DeliveryValidationService;
import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.application.PickupTicketService;
import com.ordermanagement.withdrawal.application.TicketScanService;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.domain.port.DeliveryRepository;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryDockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryRepository;
import com.ordermanagement.withdrawal.infra.InMemoryOrderRepository;
import com.ordermanagement.withdrawal.infra.InMemoryPickupTicketRepository;
import com.ordermanagement.withdrawal.infra.jpa.DeliveryDockJpaRepository;
import com.ordermanagement.withdrawal.infra.jpa.DeliveryDockRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SpringConfig {
    @Bean
    public DeliveryDockService deliveryDockService(DeliveryDockRepository deliveryDockRepository) {
        return new DeliveryDockService(deliveryDockRepository);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public DeliveryDockRepository deliveryDockRepository(DeliveryDockJpaRepository jpa) {
        return new DeliveryDockRepositoryAdapter(jpa);
    }

    @Bean
    public OrderRepository orderRepository() {
        return new InMemoryOrderRepository();
    }

    @Bean
    public OrderService orderService(OrderRepository orderRepository) {
        return new OrderService(orderRepository);
    }

    @Bean
    public PickupTicketService pickupTicketService(PickupTicketRepository ticketRepository) {
        return new PickupTicketService(ticketRepository);
    }

    @Bean
    PickupTicketRepository pickupTicketRepository() {
        return new InMemoryPickupTicketRepository();
    }

    @Bean
    public CheckInService checkInService(
            DeliveryDockService deliveryDockService,
            OrderService orderService,
            PickupTicketService pickupTicketService) {
        return new CheckInService(
                orderService,
                deliveryDockService,
                pickupTicketService
        );
    }

    @Bean
    public DeliveryValidationService deliveryValidationService(
            PickupTicketService ticketService,
            OrderService orderService,
            DeliveryDockService dockService,
            DeliveryService deliveryService
    ) {
        return new DeliveryValidationService(
                ticketService,
                orderService,
                dockService,
                deliveryService
        );
    }

    @Bean
    public DeliveryService deliveryService(DeliveryRepository deliveryRepository) {
        return new DeliveryService(deliveryRepository);
    }

    @Bean
    public DeliveryRepository deliveryRepository() {
        return new InMemoryDeliveryRepository();
    }

    @Bean
    public TicketScanService ticketScanService(
            PickupTicketService ticketService,
            OrderService orderService,
            DeliveryDockService dockService
    ) {
        return new TicketScanService(
                ticketService,
                orderService,
                dockService
        );
    }
}
