package com.ordermanagement.withdrawal.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.controller.dto.OrderDto;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;

@ExtendWith(MockitoExtension.class)
class OrderResourceTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderRessource orderResource;

    private Order order1;
    private Order order2;

    @BeforeEach
    void setUp() {
        order1 = Order.builder()
                .orderId(1L)
                .totalAmount(50)
                .readyAt(null)
                .status(OrderStatus.PENDING)
                .dockNumber(null)
                .customerUserId(3L)
                .build();

        order2 = Order.builder()
                .orderId(2L)
                .totalAmount(100)
                .readyAt(LocalDateTime.now())
                .status(OrderStatus.READY_TO_DELIVER)
                .dockNumber(null)
                .customerUserId(5L)
                .build();
    }

    @Test
    void testListOrders() {
        when(orderService.listOrders()).thenReturn(Set.of(order1, order2));

        ResponseEntity<Set<OrderDto>> response = orderResource.listOrders();

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).hasSize(2);
        verify(orderService).listOrders();
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void testGetOrderById() {
        when(orderService.getOrder(1L)).thenReturn(order1);

        ResponseEntity<OrderDto> response = orderResource.getOrderById(1L);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getOrderId()).isEqualTo(1L);
        verify(orderService).getOrder(1L);
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void testGetOrderByCustomerUserId() {
        when(orderService.findOrderByCustomerId(5L)).thenReturn(order2);

        ResponseEntity<OrderDto> response = orderResource.getOrderByCustomerUserId(5L);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getOrderId()).isEqualTo(2L);
        verify(orderService).findOrderByCustomerId(5L);
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void testListOrdersWaitingAtDock() {
        when(orderService.listOrdersWaitingAtDock()).thenReturn(Set.of(order1));

        ResponseEntity<Set<OrderDto>> response = orderResource.listOrdersWaitingAtDock();

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).hasSize(1);
        verify(orderService).listOrdersWaitingAtDock();
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void testAssignDock() {
        ResponseEntity<Void> response = orderResource.assignDock(1L, 1);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        verify(orderService).assignDockToOrder(1L, 1);
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void testUpdateStatus() {
        when(orderService.getOrder(1L)).thenReturn(order1);

        ResponseEntity<Void> response = orderResource.updateStatus(1L, String.valueOf(OrderStatus.READY_TO_DELIVER));

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        verify(orderService).getOrder(1L);
        verify(orderService).updateOrder(any(Order.class));
        verifyNoMoreInteractions(orderService);
    }
}
