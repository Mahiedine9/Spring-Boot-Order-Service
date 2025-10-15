package com.ordermanagement.withdrawal.features;

import com.ordermanagement.withdrawal.application.DockService;
import com.ordermanagement.withdrawal.domain.port.DockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryUserRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class SpringTestConfig {

    @Bean
    public DockService dockService(DockRepository dockRepository, InMemoryUserRepository userRepository) {
        return new DockService(dockRepository, userRepository);
    }
}
