package com.ordermanagement.preparation.features;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryUserRepository;
import com.ordermanagement.preparation.infra.ProductEventPublisher;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class SpringTestConfig {
    @MockBean
    private ProductRepository productRepository;

    @MockBean
    private InMemoryUserRepository userRepository;

    @Bean
    public ProductService productService(ProductRepository productRepository,
                                         ProductEventPublisher productEventPublisher) {
        return new ProductService(productRepository, productEventPublisher);
    }
}
