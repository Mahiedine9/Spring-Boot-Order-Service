package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.DeliveryCatalog;
import com.ordermanagement.withdrawal.domain.exception.DeliveryException;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.port.DeliveryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    private DeliveryRepository deliveryRepository;
    private DeliveryService deliveryService;

    private Delivery delivery1;
    private Delivery delivery2;
    private DeliveryCatalog catalog;

    @BeforeEach
    void setUp() {
        deliveryRepository = mock(DeliveryRepository.class);
        deliveryService = new DeliveryService(deliveryRepository);

        delivery1 = Delivery.builder()
                .id(1L)
                .orderId(101L)
                .dockId(5L)
                .employeeId(99L)
                .deliveredAt(LocalDateTime.now())
                .build();

        delivery2 = Delivery.builder()
                .id(2L)
                .orderId(102L)
                .dockId(6L)
                .employeeId(88L)
                .deliveredAt(LocalDateTime.now())
                .build();

        Set<Delivery> deliveries = new HashSet<>();
        deliveries.add(delivery1);
        deliveries.add(delivery2);
        catalog = DeliveryCatalog.with(deliveries);

        when(deliveryRepository.get()).thenReturn(catalog);
    }

    @Test
    void listDeliveries_shouldReturnAllDeliveries() {
        Set<Delivery> result = deliveryService.listDeliveries();

        assertEquals(2, result.size());
        assertTrue(result.contains(delivery1));
        assertTrue(result.contains(delivery2));

        verify(deliveryRepository).get();
    }

    @Test
    void getDelivery_shouldReturnDelivery_whenExists() {
        when(deliveryRepository.findById(1L)).thenReturn(Optional.of(delivery1));

        Delivery result = deliveryService.getDelivery(1L);

        assertEquals(1L, result.getId());
        assertEquals(101L, result.getOrderId());
        verify(deliveryRepository).findById(1L);
    }

    @Test
    void getDelivery_shouldThrowException_whenNotFound() {
        when(deliveryRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(DeliveryException.class, () -> deliveryService.getDelivery(999L));
        verify(deliveryRepository).findById(999L);
    }

    @Test
    void createDelivery_shouldAddDeliveryToRepository() {
        Delivery newDelivery = Delivery.builder()
                .id(3L)
                .orderId(103L)
                .dockId(7L)
                .employeeId(77L)
                .deliveredAt(LocalDateTime.now())
                .build();

        deliveryService.createDelivery(newDelivery);

        verify(deliveryRepository).save(argThat(updatedCatalog ->
                updatedCatalog.getDeliveries().contains(newDelivery) &&
                updatedCatalog.getDeliveries().size() == 3
        ));
    }

    @Test
    void updateDelivery_shouldUpdateExistingDelivery() {
        Delivery updatedDelivery = Delivery.builder()
                .id(1L)
                .orderId(101L)
                .dockId(99L) // modification ici
                .employeeId(99L)
                .deliveredAt(LocalDateTime.now())
                .build();

        deliveryService.updateDelivery(updatedDelivery);

        verify(deliveryRepository).save(argThat(updatedCatalog ->
                updatedCatalog.getDeliveries().stream()
                        .anyMatch(d -> d.getId().equals(1L) && d.getDockId().equals(99L))
        ));
    }

    @Test
    void updateDelivery_shouldThrowException_whenDeliveryNotFound() {
        Delivery unknownDelivery = Delivery.builder()
                .id(999L)
                .orderId(999L)
                .dockId(9L)
                .employeeId(9L)
                .deliveredAt(LocalDateTime.now())
                .build();

        assertThrows(DeliveryException.class, () -> deliveryService.updateDelivery(unknownDelivery));
        verify(deliveryRepository, never()).save(any());
    }
}
