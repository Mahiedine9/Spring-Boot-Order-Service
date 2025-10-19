package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.exception.ReadyOrderException;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private ReadyOrder order1;
    private ReadyOrder order2;
    private ReadyOrder order3;
    private OrderCatalog catalog;

    @BeforeEach
    void setUp() {
        order1 = ReadyOrder.builder()
                .orderId(1L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("50.00"))
                .status("READY")
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        order2 = ReadyOrder.builder()
                .orderId(2L)
                .customerUserId(101L)
                .totalAmount(new BigDecimal("75.50"))
                .status("WAITING_AT_DOCK")
                .dockNumber(5)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        order3 = ReadyOrder.builder()
                .orderId(3L)
                .customerUserId(102L)
                .totalAmount(new BigDecimal("120.00"))
                .status("DELIVERED")
                .dockNumber(10)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        Set<ReadyOrder> orders = new HashSet<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        catalog = OrderCatalog.with(orders);
    }

    @Test
    void listOrders_shouldReturnAllOrders() {
        when(orderRepository.get()).thenReturn(catalog);

        Set<ReadyOrder> result = orderService.listOrders();

        assertThat(result).hasSize(3);
        assertThat(result).contains(order1, order2, order3);
        verify(orderRepository).get();
    }

    @Test
    void listOrders_shouldReturnEmptySetWhenNoOrders() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        Set<ReadyOrder> result = orderService.listOrders();

        assertThat(result).isEmpty();
        verify(orderRepository).get();
    }

    @Test
    void getOrder_shouldReturnOrderWhenExists() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order1));

        ReadyOrder result = orderService.getOrder(1L);

        assertThat(result).isEqualTo(order1);
        assertThat(result.getOrderId()).isEqualTo(1L);
        verify(orderRepository).findById(1L);
    }

    @Test
    void getOrder_shouldThrowExceptionWhenOrderNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.getOrder(999L))
                .isInstanceOf(ReadyOrderException.class);
                

        verify(orderRepository).findById(999L);
    }

    @Test
    void findReadyOrderByCustomerUserId_shouldReturnOrderWhenExists() {
        when(orderRepository.findReadyOrderByCustomerUserId(100L))
                .thenReturn(Optional.of(order1));

        ReadyOrder result = orderService.findReadyOrderByCustomerUserId(100L);

        assertThat(result).isEqualTo(order1);
        assertThat(result.getCustomerUserId()).isEqualTo(100L);
        verify(orderRepository).findReadyOrderByCustomerUserId(100L);
    }

    @Test
    void findReadyOrderByCustomerUserId_shouldThrowExceptionWhenNotFound() {
        when(orderRepository.findReadyOrderByCustomerUserId(999L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.findReadyOrderByCustomerUserId(999L))
                .isInstanceOf(ReadyOrderException.class);

        verify(orderRepository).findReadyOrderByCustomerUserId(999L);
    }

    @Test
    void updateOrder_shouldUpdateExistingOrder() {
        ReadyOrder updatedOrder = ReadyOrder.builder()
                .orderId(1L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("60.00"))
                .status("WAITING_AT_DOCK")
                .dockNumber(3)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        when(orderRepository.get()).thenReturn(catalog);

        orderService.updateOrder(updatedOrder);

        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());

        OrderCatalog savedCatalog = catalogCaptor.getValue();
        assertThat(savedCatalog.getReadyOrders()).hasSize(3);

        Optional<ReadyOrder> updated = savedCatalog.getReadyOrders().stream()
                .filter(o -> o.getOrderId().equals(1L))
                .findFirst();

        assertThat(updated).isPresent();
        assertThat(updated.get().getStatus()).isEqualTo("WAITING_AT_DOCK");
        assertThat(updated.get().getDockNumber()).isEqualTo(3);
        assertThat(updated.get().getTotalAmount()).isEqualTo(new BigDecimal("60.00"));
    }

    @Test
    void updateOrder_shouldThrowExceptionWhenOrderNotFound() {
        ReadyOrder nonExistentOrder = ReadyOrder.builder()
                .orderId(999L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("50.00"))
                .status("READY")
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        when(orderRepository.get()).thenReturn(catalog);

        assertThatThrownBy(() -> orderService.updateOrder(nonExistentOrder))
                .isInstanceOf(ReadyOrderException.class);

        verify(orderRepository, never()).save(any());
    }

    @Test
    void assignDockToOrder_shouldAssignDockSuccessfully() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order1));
        when(orderRepository.get()).thenReturn(catalog);

        orderService.assignDockToOrder(1L, 7);

        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());

        OrderCatalog savedCatalog = catalogCaptor.getValue();
        Optional<ReadyOrder> updated = savedCatalog.getReadyOrders().stream()
                .filter(o -> o.getOrderId().equals(1L))
                .findFirst();

        assertThat(updated).isPresent();
        assertThat(updated.get().getDockNumber()).isEqualTo(7);
    }

    @Test
    void assignDockToOrder_shouldThrowExceptionWhenOrderNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.assignDockToOrder(999L, 5))
                .isInstanceOf(ReadyOrderException.class);

        verify(orderRepository, never()).save(any());
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnOnlyWaitingOrders() {
        when(orderRepository.get()).thenReturn(catalog);

        Set<ReadyOrder> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).hasSize(1);
        assertThat(result).contains(order2);
        assertThat(result).doesNotContain(order1, order3);

        ReadyOrder waitingOrder = result.iterator().next();
        assertThat(waitingOrder.getStatus()).isEqualTo("WAITING_AT_DOCK");
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnEmptySetWhenNoWaitingOrders() {
        Set<ReadyOrder> onlyReadyOrders = new HashSet<>();
        onlyReadyOrders.add(order1);
        onlyReadyOrders.add(order3);
        OrderCatalog readyCatalog = OrderCatalog.with(onlyReadyOrders);

        when(orderRepository.get()).thenReturn(readyCatalog);

        Set<ReadyOrder> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).isEmpty();
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnEmptySetWhenCatalogEmpty() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        Set<ReadyOrder> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).isEmpty();
        verify(orderRepository).get();
    }

    @Test
    void updateOrder_shouldHandleEmptyCatalog() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        assertThatThrownBy(() -> orderService.updateOrder(order1))
                .isInstanceOf(ReadyOrderException.class);

        verify(orderRepository, never()).save(any());
    }
}   