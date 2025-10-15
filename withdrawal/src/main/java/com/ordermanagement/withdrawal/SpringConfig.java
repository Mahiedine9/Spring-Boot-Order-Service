package com.ordermanagement.withdrawal;

import com.ordermanagement.withdrawal.application.DockService;
import com.ordermanagement.withdrawal.domain.port.DockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
    @Bean DockService dockService(DockRepository docks, InMemoryUserRepository users){
        return new DockService(docks, users);
    }
}
