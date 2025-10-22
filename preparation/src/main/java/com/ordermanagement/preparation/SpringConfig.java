package com.ordermanagement.preparation;

import com.ordermanagement.preparation.application.OrderPickingService;
import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.application.PreparationStatsService;
import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import com.ordermanagement.preparation.domain.port.PreparationRepository;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.OrderReadyEventPublisher;
import com.ordermanagement.preparation.infra.jpa.JpaOrderRepository;
import com.ordermanagement.preparation.infra.jpa.JpaOrderRepositoryAdapter;
import com.ordermanagement.preparation.infra.jpa.JpaPreparationRepository;
import com.ordermanagement.preparation.infra.jpa.JpaPreparationRepositoryAdapter;
import com.ordermanagement.preparation.infra.jpa.JpaPreparationZoneRepository;
import com.ordermanagement.preparation.infra.jpa.JpaPreparationZoneRepositoryAdapter;
import com.ordermanagement.preparation.infra.jpa.JpaProductRepository;
import com.ordermanagement.preparation.infra.jpa.JpaProductRepositoryAdapter;
import com.ordermanagement.preparation.infra.mappers.OrderDaoMapper;
import com.ordermanagement.preparation.infra.mappers.PreparationDaoMapper;
import com.ordermanagement.preparation.infra.mappers.PreparationZoneDaoMapper;
import com.ordermanagement.preparation.infra.mappers.ProductDaoMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SpringConfig {
    @Bean
    public ProductService productService(ProductRepository productRepository) {
        return new ProductService(productRepository);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public ProductRepository productRepository(JpaProductRepository jpaProductRepository,
                                               ProductDaoMapper productDaoMapper) {
        return new JpaProductRepositoryAdapter(jpaProductRepository, productDaoMapper);
    }

    @Bean
    public OrderRepository orderRepository(JpaOrderRepository jpaOrderRepository,
                                           OrderDaoMapper orderDaoMapper
    ) {
        return new JpaOrderRepositoryAdapter(jpaOrderRepository, orderDaoMapper);
    }

    @Bean
    public PreparationRepository preparationRepository(JpaPreparationRepository jpaPreparationRepository,
                                                       PreparationDaoMapper preparationDaoMapper) {
        return new JpaPreparationRepositoryAdapter(jpaPreparationRepository, preparationDaoMapper);
    }

    @Bean
    public PreparationZoneRepository preparationZoneRepository(JpaPreparationZoneRepository jpaPreparationZoneRepository,
                                                               PreparationZoneDaoMapper preparationZoneDaoMapper) {
        return new JpaPreparationZoneRepositoryAdapter(jpaPreparationZoneRepository, preparationZoneDaoMapper);
    }

    @Bean
    public PreparationZoneService preparationZoneService(PreparationZoneRepository preparationZoneRepository) {
        return new PreparationZoneService(preparationZoneRepository);
    }

    @Bean
    public OrderPreparationService preparationService(OrderRepository orderRepository,
                                                      OrderReadyEventPublisher orderReadyEventPublisher,
                                                      PreparationRepository preparationRepository) {
        return new OrderPreparationService(orderRepository, orderReadyEventPublisher, preparationRepository);
    }

    @Bean
    public PreparationStatsService preparationStatsService(PreparationRepository preparationRepository) {
        return new PreparationStatsService(preparationRepository);
    }

    @Bean
    public OrderPickingService aislePickingService(ProductRepository productRepository) {
        return new OrderPickingService(productRepository);
    }

    @Bean
    public ProductDaoMapper productDaoMapper() {
        return new ProductDaoMapper();
    }

    @Bean 
    public PreparationDaoMapper preparationDaoMapper() {
        return new PreparationDaoMapper();
    }

    @Bean
    public PreparationZoneDaoMapper preparationZoneDaoMapper() {
        return new PreparationZoneDaoMapper();
    }

    @Bean
    public OrderDaoMapper orderDaoMapper(ProductDaoMapper productDaoMapper) {
        return new OrderDaoMapper(productDaoMapper);
    }
}
