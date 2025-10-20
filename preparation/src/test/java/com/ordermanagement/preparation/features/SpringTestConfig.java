package com.ordermanagement.preparation.features;

import com.ordermanagement.preparation.application.AislePickingService;
import com.ordermanagement.preparation.application.PickingListService;
import com.ordermanagement.preparation.application.PreparationService;
import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.port.CommandRepository;
import com.ordermanagement.preparation.domain.port.LockerRepository;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryPreparationZoneRepository;
import com.ordermanagement.preparation.infra.InMemoryProductRepository;
import com.ordermanagement.preparation.infra.ProductEventPublisher;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class SpringTestConfig {
    @MockBean
    private ProductRepository productRepository;

    @Bean
    public ProductService productService(ProductRepository productRepository,
                                         ProductEventPublisher productEventPublisher) {
        return new ProductService(productRepository, productEventPublisher);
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
    public AislePickingService aislePickingService(ProductRepository productRepository) {
        return new AislePickingService(productRepository);
    }

    @Bean
    public PickingListService pickingListService(ProductRepository productRepository) {
        return new PickingListService(productRepository);
    }
}
