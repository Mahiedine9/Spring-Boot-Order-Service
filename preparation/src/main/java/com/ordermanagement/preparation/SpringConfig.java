package com.ordermanagement.preparation;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.ProductEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SpringConfig {
    @Bean
    public ProductService productService(ProductRepository productRepository,
                                         ProductEventPublisher productEventPublisher) {
        return new ProductService(productRepository, productEventPublisher);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
