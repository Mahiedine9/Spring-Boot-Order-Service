package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeliveryDockServiceTest {

    @Mock
    private DeliveryDockRepository deliveryDockRepository;

    private DeliveryDockService deliveryDockService;

    private DeliveryDockCatalog docksCatalog;

    @BeforeEach
    void setUp() {
        deliveryDockService = new DeliveryDockService(deliveryDockRepository);

        docksCatalog = DeliveryDockCatalog.with(Set.of(
                DeliveryDock.builder()
                        .number(30)
                        .coordinate(Coordinate.of(23, 28))
                        .size(Size.of(500, 300))
                        .build(),
                DeliveryDock.builder()
                        .number(27)
                        .coordinate(Coordinate.of(22, 20))
                        .size(Size.of(52, 72))
                        .build(),
                DeliveryDock.builder()
                        .number(10)
                        .coordinate(Coordinate.of(2, 3))
                        .size(Size.of(50, 330))
                        .build()
        ));

        when(deliveryDockRepository.get()).thenReturn(docksCatalog);
    }

    @Test
    void get_docks_returns_available_docks() {
        // When
        Set<DeliveryDock> result = deliveryDockService.listDocks();

        // Then
        assertThat(result).containsExactlyElementsOf(docksCatalog.getDeliveryDocks());
    }

    @Test
    void create_dock_saves_new_dock() {
        // Given
        DeliveryDock newDock = DeliveryDock.builder()
                .number(30)
                .coordinate(Coordinate.of(23, 28))
                .size(Size.of(500, 300))
                .build();


        // When
        deliveryDockService.createDock(User.adminFrom("admin"), newDock);

        // Then
        assertThat(deliveryDockRepository.get().getDeliveryDocks())
                .contains(newDock);

        verify(deliveryDockRepository, times(1)).save(any());
    }

    @Test
    void update_dock_updates_existing_dock() {
        // Given
        DeliveryDock updatedDock = DeliveryDock.builder()
                .number(30)
                .coordinate(Coordinate.of(23, 28))
                .size(Size.of(500, 300))
                .build();

        // When
        deliveryDockService.updateDock(User.adminFrom("admin"), updatedDock);

        // Then
        assertThat(deliveryDockRepository.get().getDeliveryDocks())
                .contains(updatedDock);

        verify(deliveryDockRepository, times(1)).save(any());
    }
}