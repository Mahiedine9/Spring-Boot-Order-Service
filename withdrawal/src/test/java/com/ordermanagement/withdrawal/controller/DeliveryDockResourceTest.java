package com.ordermanagement.withdrawal.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.controller.dto.CreateDockRequest;
import com.ordermanagement.withdrawal.controller.dto.CreateDockResponse;
import com.ordermanagement.withdrawal.controller.dto.DeliveryDockDto;
import com.ordermanagement.withdrawal.controller.dto.UpdateDockRequest;
import com.ordermanagement.withdrawal.controller.dto.UpdateDockResponse;
import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;

@ExtendWith(MockitoExtension.class)
public class DeliveryDockResourceTest {
    
    @Mock
    private DeliveryDockService deliveryDockService;

    @InjectMocks
    private DeliveryDockResource deliveryDockResource;

    private DeliveryDock dock1;
    private DeliveryDock dock2;

    @BeforeEach
    void setUp() {
        dock1 = DeliveryDock.builder()
                .number(1)
                .coordinate(Coordinate.of(10, 20))
                .size(Size.of(10, 20))
                .isAvailable(true)
                .build();

        dock2 = DeliveryDock.builder()
                .number(2)
                .coordinate(Coordinate.of(30, 40))
                .size(Size.of(15, 20))
                .isAvailable(false)
                .build();
    }

     @Test
    void testListDocks() {
        when(deliveryDockService.listDocks()).thenReturn(Set.of(dock1, dock2));

        Set<DeliveryDockDto> result = deliveryDockResource.listDocks();

        assertThat(result).hasSize(2);
        assertThat(result).extracting("number").containsExactlyInAnyOrder(1, 2);

        verify(deliveryDockService).listDocks();
        verifyNoMoreInteractions(deliveryDockService);
    }

    @Test
    void testGetDock() {
        when(deliveryDockService.getDock(1)).thenReturn(dock1);
        
        DeliveryDockDto result = deliveryDockResource.getDock(1);

        assertThat(result.getNumber()).isEqualTo(1);
        assertThat(result.getCoordinate()).isEqualTo(dock1.getCoordinate());
        verify(deliveryDockService).getDock(1);
        verifyNoMoreInteractions(deliveryDockService);
    }

    @Test
    void testCreateDock() {
        CreateDockRequest request = new CreateDockRequest(3, Coordinate.of(5, 5), Size.of(10, 10));

        CreateDockResponse response = deliveryDockResource.createDock(request);

        assertThat(response.getDockNumber()).isEqualTo(3);
        verify(deliveryDockService).createDock(any(DeliveryDock.class));
        verifyNoMoreInteractions(deliveryDockService);
    }

    @Test
    void testUpdateDock() {
        when(deliveryDockService.getDock(1)).thenReturn(dock1);

        UpdateDockRequest request = new UpdateDockRequest(Coordinate.of(99, 99), null, false);

        UpdateDockResponse response = deliveryDockResource.updateDock(1, request);

        assertThat(response.getDockNumber()).isEqualTo(1);
        assertThat(response.getAvailable()).isFalse();
        assertThat(response.getCoordinate()).contains("99");

        verify(deliveryDockService).getDock(1);
        verify(deliveryDockService).updateDock(any(DeliveryDock.class));
        verifyNoMoreInteractions(deliveryDockService);
    }

    @Test
    void testDeleteDock() {
        deliveryDockResource.deleteDock(1);

        verify(deliveryDockService).deleteDock(1);
        verifyNoMoreInteractions(deliveryDockService);
    }
}
