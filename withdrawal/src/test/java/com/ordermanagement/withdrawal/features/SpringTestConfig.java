
package com.ordermanagement.withdrawal.features;
import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.infra.InMemoryDeliveryDockRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class SpringTestConfig {

    @MockBean
    private InMemoryDeliveryDockRepository dockRepository;

    @Bean
    public DeliveryDockService deliveryDockService() {
        return new DeliveryDockService(dockRepository);
    }

}