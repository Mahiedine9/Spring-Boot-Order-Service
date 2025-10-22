package com.ordermanagement.preparation.features;

import com.ordermanagement.preparation.application.OrderPickingService;
import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import com.ordermanagement.preparation.domain.port.PreparationRepository;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryPreparationZoneRepository;
import com.ordermanagement.preparation.infra.OrderReadyEventPublisher;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class SpringTestConfig {
    @MockBean
    private ProductRepository productRepository;

    @MockBean
    private OrderRepository orderRepository;

    @MockBean
    private PreparationRepository preparationRepository;

    @Bean
    public ProductService productService(ProductRepository productRepository) {
        return new ProductService(productRepository);
    }

    @Bean
    public PreparationZoneService preparationZoneService(PreparationZoneRepository preparationZoneRepository) {
        return new PreparationZoneService(preparationZoneRepository);
    }

    @Bean
    public PreparationZoneRepository preparationZoneRepository() {
        return new InMemoryPreparationZoneRepository();
    }

    @Bean
    public OrderPickingService aislePickingService(ProductRepository productRepository) {
        return new OrderPickingService(productRepository);
    }

    @Bean
    public OrderPreparationService orderPreparationService(OrderRepository orderRepository,
                                                           OrderReadyEventPublisher orderReadyEventPublisher,
                                                           PreparationRepository preparationRepository) {
        return new OrderPreparationService(orderRepository, orderReadyEventPublisher, preparationRepository);
    }
}
