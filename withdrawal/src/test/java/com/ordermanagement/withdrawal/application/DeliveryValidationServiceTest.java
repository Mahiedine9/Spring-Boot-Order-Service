package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryValidationServiceTest {

    private PickupTicketService ticketService;
    private OrderService orderService;
    private DeliveryDockService dockService;
    private DeliveryService deliveryService;

    private DeliveryValidationService validationService;

    private PickupTicket ticket;
    private Order order;
    private DeliveryDock dock;

    @BeforeEach
    void setUp() {
        ticketService = mock(PickupTicketService.class);
        orderService = mock(OrderService.class);
        dockService = mock(DeliveryDockService.class);
        deliveryService = mock(DeliveryService.class);

        validationService = new DeliveryValidationService(
                ticketService, orderService, dockService, deliveryService
        );

        ticket = PickupTicket.builder()
                .ticketId(1L)
                .orderId(101L)
                .dockNumber(5)
                .barcode("ABC123")
                .customerNameSnapshot("John Doe")
                .createdAt(LocalDateTime.now())
                .build();

        order = Order.builder()
                .orderId(101L)
                .status(OrderStatus.READY_TO_DELIVER)
                .build();

        dock = DeliveryDock.builder()
                .number(5)
                .coordinate(null)
                .size(null)
                .isAvailable(false)
                .build();
    }

    @Test
    void validateDelivery_shouldUpdateTicketOrderDockAndCreateDelivery() {
        when(ticketService.getTicketByBarcode("ABC123")).thenReturn(ticket);
        when(orderService.getOrder(101L)).thenReturn(order);
        when(dockService.getDock(5)).thenReturn(dock);

        validationService.validateDelivery("ABC123", 99L);

        assertTrue(ticket.isCompleted());
        verify(ticketService).updateTicket(ticket);

        verify(orderService).updateOrder(argThat(o -> o.getStatus().equals(OrderStatus.DELIVERED)));

        verify(dockService).updateDock(argThat(d -> d.isAvailable() && d.getNumber() == 5));

        verify(deliveryService).createDelivery(argThat(delivery ->
                delivery.getOrderId().equals(101L) &&
                delivery.getDockId().equals(5L) &&
                delivery.getEmployeeId().equals(99L)
        ));

        verify(ticketService).getTicketByBarcode("ABC123");
        verify(orderService).getOrder(101L);
        verify(dockService).getDock(5);
    }

    @Test
    void validateDelivery_shouldThrowException_whenTicketAlreadyUsed() {
        ticket.markAsCompleted();
        when(ticketService.getTicketByBarcode("ABC123")).thenReturn(ticket);

        assertThrows(PickupTicketException.class, () -> validationService.validateDelivery("ABC123", 99L));

        verify(ticketService).getTicketByBarcode("ABC123");
        verify(orderService, never()).getOrder(any());
        verify(dockService, never()).getDock(anyInt());
        verify(ticketService, never()).updateTicket(any());
        verify(orderService, never()).updateOrder(any());
        verify(dockService, never()).updateDock(any());
        verify(deliveryService, never()).createDelivery(any());
    }

    @Test
    void validateDelivery_shouldPropagateException_whenTicketNotFound() {
        when(ticketService.getTicketByBarcode("NOT_FOUND"))
                .thenThrow(PickupTicketException.notFoundWithBarcode("NOT_FOUND"));

        assertThrows(PickupTicketException.class, () -> validationService.validateDelivery("NOT_FOUND", 99L));

        verify(ticketService).getTicketByBarcode("NOT_FOUND");
        verify(orderService, never()).getOrder(any());
        verify(dockService, never()).getDock(anyInt());
        verify(ticketService, never()).updateTicket(any());
        verify(deliveryService, never()).createDelivery(any());
    }
}