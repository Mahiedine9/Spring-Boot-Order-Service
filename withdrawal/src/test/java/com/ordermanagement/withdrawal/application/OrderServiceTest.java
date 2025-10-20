package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.exception.OrderException;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import org.aspectj.weaver.ast.Or;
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

    private Order order1;
    private Order order2;
    private Order order3;
    private OrderCatalog catalog;

    @BeforeEach
    void setUp() {
        order1 = Order.builder()
                .orderId(1L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("50.00"))
                .status(OrderStatus.READY_TO_DELIVER)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        order2 = Order.builder()
                .orderId(2L)
                .customerUserId(101L)
                .totalAmount(new BigDecimal("75.50"))
                .status(OrderStatus.READY_TO_DELIVER)
                .dockNumber(5)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        order3 = Order.builder()
                .orderId(3L)
                .customerUserId(102L)
                .totalAmount(new BigDecimal("120.00"))
                .status(OrderStatus.DELIVERED)
                .dockNumber(10)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        Set<Order> orders = new HashSet<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        catalog = OrderCatalog.with(orders);
    }

    @Test
    void listOrders_shouldReturnAllOrders() {
        when(orderRepository.get()).thenReturn(catalog);

        Set<Order> result = orderService.listOrders();

        assertThat(result)
                .hasSize(3)
                .contains(order1, order2, order3);
        verify(orderRepository).get();
    }

    @Test
    void listOrders_shouldReturnEmptySetWhenNoOrders() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        Set<Order> result = orderService.listOrders();

        assertThat(result).isEmpty();
        verify(orderRepository).get();
    }

    @Test
    void getOrder_shouldReturnOrderWhenExists() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order1));

        Order result = orderService.getOrder(1L);

        assertThat(result).isEqualTo(order1);
        assertThat(result.getOrderId()).isEqualTo(1L);
        verify(orderRepository).findById(1L);
    }

    @Test
    void getOrder_shouldThrowExceptionWhenOrderNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.getOrder(999L))
                .isInstanceOf(OrderException.class);


        verify(orderRepository).findById(999L);
    }

    @Test
    void findOrderByCustomerUserId_shouldReturnOrderWhenExistsId() {
        when(orderRepository.findOrderByCustomer(100L))
                .thenReturn(Optional.of(order1));

        Order result = orderService.findOrderByCustomerId(100L);

        assertThat(result).isEqualTo(order1);
        assertThat(result.getCustomerUserId()).isEqualTo(100L);
        verify(orderRepository).findOrderByCustomer(100L);
    }

    @Test
    void findOrderByCustomer_Id_shouldThrowExceptionWhenNotFound() {
        when(orderRepository.findOrderByCustomer(999L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.findOrderByCustomerId(999L))
                .isInstanceOf(OrderException.class);

        verify(orderRepository).findOrderByCustomer(999L);
    }

    @Test
    void updateOrder_shouldUpdateExistingOrder() {
        Order updatedOrder = Order.builder()
                .orderId(1L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("60.00"))
                .status(OrderStatus.READY_TO_DELIVER)
                .dockNumber(3)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        when(orderRepository.get()).thenReturn(catalog);

        orderService.updateOrder(updatedOrder);

        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());

        OrderCatalog savedCatalog = catalogCaptor.getValue();
        assertThat(savedCatalog.getOrders()).hasSize(3);

        Optional<Order> updated = savedCatalog.getOrders().stream()
                .filter(o -> o.getOrderId().equals(1L))
                .findFirst();

        assertThat(updated).isPresent();
        assertThat(updated.get().getStatus()).isEqualTo(OrderStatus.READY_TO_DELIVER);
        assertThat(updated.get().getDockNumber()).isEqualTo(3);
        assertThat(updated.get().getTotalAmount()).isEqualTo(new BigDecimal("60.00"));
    }

    @Test
    void updateOrder_shouldThrowExceptionWhenOrderNotFound() {
        Order nonExistentOrder = Order.builder()
                .orderId(999L)
                .customerUserId(100L)
                .totalAmount(new BigDecimal("50.00"))
                .status(OrderStatus.READY_TO_DELIVER)
                .readyAt(LocalDateTime.now())
                .lastStatusChange(LocalDateTime.now())
                .build();

        when(orderRepository.get()).thenReturn(catalog);

        assertThatThrownBy(() -> orderService.updateOrder(nonExistentOrder))
                .isInstanceOf(OrderException.class);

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
        Optional<Order> updated = savedCatalog.getOrders().stream()
                .filter(o -> o.getOrderId().equals(1L))
                .findFirst();

        assertThat(updated).isPresent();
        assertThat(updated.get().getDockNumber()).isEqualTo(7);
    }

    @Test
    void assignDockToOrder_shouldThrowExceptionWhenOrderNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.assignDockToOrder(999L, 5))
                .isInstanceOf(OrderException.class);

        verify(orderRepository, never()).save(any());
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnOnlyWaitingOrders() {
        when(orderRepository.get()).thenReturn(catalog);

        Set<Order> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).hasSize(1);
        assertThat(result).contains(order2);
        assertThat(result).doesNotContain(order1, order3);

        Order waitingOrder = result.iterator().next();

        assertThat(waitingOrder.getStatus()).isEqualTo(OrderStatus.READY_TO_DELIVER);
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnEmptySetWhenNoWaitingOrders() {
        Set<Order> onlyOrders = new HashSet<>();
        onlyOrders.add(order1);
        onlyOrders.add(order3);
        OrderCatalog readyCatalog = OrderCatalog.with(onlyOrders);

        when(orderRepository.get()).thenReturn(readyCatalog);

        Set<Order> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).isEmpty();
    }

    @Test
    void listOrdersWaitingAtDock_shouldReturnEmptySetWhenCatalogEmpty() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        Set<Order> result = orderService.listOrdersWaitingAtDock();

        assertThat(result).isEmpty();
        verify(orderRepository).get();
    }

    @Test
    void updateOrder_shouldHandleEmptyCatalog() {
        when(orderRepository.get()).thenReturn(OrderCatalog.EMPTY);

        assertThatThrownBy(() -> orderService.updateOrder(order1))
                .isInstanceOf(OrderException.class);

        verify(orderRepository, never()).save(any());
    }
}   