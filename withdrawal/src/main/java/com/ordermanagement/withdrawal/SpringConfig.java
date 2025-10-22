package com.ordermanagement.withdrawal;

import com.ordermanagement.withdrawal.application.CheckInService;
import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.application.DeliveryService;
import com.ordermanagement.withdrawal.application.DeliveryStatisticsService;
import com.ordermanagement.withdrawal.application.DeliveryValidationService;
import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.application.PickupTicketService;
import com.ordermanagement.withdrawal.application.TicketScanService;
import com.ordermanagement.withdrawal.domain.port.ClientRepository;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.domain.port.DeliveryRepository;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryRepository;
import com.ordermanagement.withdrawal.infra.jpa.DeliveryDockJpaRepository;
import com.ordermanagement.withdrawal.infra.jpa.DeliveryDockRepositoryAdapter;
import com.ordermanagement.withdrawal.infra.jpa.OrderJpaRepository;
import com.ordermanagement.withdrawal.infra.jpa.OrderRepositoryAdapter;
import com.ordermanagement.withdrawal.infra.mappers.OrderDaoMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
    public OrderRepository orderRepository(OrderJpaRepository orderJpaRepository,
                                           OrderDaoMapper orderDaoMapper) {
        return new OrderRepositoryAdapter(orderJpaRepository, orderDaoMapper);
    }

    @Bean
    public OrderService orderService(OrderRepository orderRepository,
                                     PickupTicketRepository pickupTicketRepository ) {
        return new OrderService(orderRepository, pickupTicketRepository);
    }

    @Bean
    public PickupTicketService pickupTicketService(PickupTicketRepository ticketRepository) {
        return new PickupTicketService(ticketRepository);
    }

    @Bean
    public CheckInService checkInService(
            DeliveryDockService deliveryDockService,
            OrderService orderService,
            PickupTicketService pickupTicketService,
            ClientRepository clientRepository) {
        return new CheckInService(
                orderService,
                deliveryDockService,
                pickupTicketService,
                clientRepository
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

    @Bean
    public OrderDaoMapper orderMapper() {
        return new OrderDaoMapper();
    }

    @Bean
    public DeliveryStatisticsService deliveryStatisticsService(DeliveryService deliveryService,
                                                               OrderService orderService) {
        return new DeliveryStatisticsService(deliveryService, orderService);
    }
}
