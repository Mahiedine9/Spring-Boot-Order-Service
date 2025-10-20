package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TicketScanServiceTest {

    private PickupTicketService ticketService;
    private OrderService orderService;
    private DeliveryDockService dockService;
    private TicketScanService scanService;

    private PickupTicket ticket;
    private Order order;
    private DeliveryDock dock;

    @BeforeEach
    void setUp() {
        ticketService = mock(PickupTicketService.class);
        orderService = mock(OrderService.class);
        dockService = mock(DeliveryDockService.class);

        scanService = new TicketScanService(ticketService, orderService, dockService);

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
                .isAvailable(true)
                .build();
    }

    @Test
    void scanBarcode_shouldReturnTicketScanInfo_whenTicketIsValid() {
        when(ticketService.getTicketByBarcode("ABC123")).thenReturn(ticket);
        when(orderService.getOrder(101L)).thenReturn(order);
        when(dockService.getDock(5)).thenReturn(dock);

        TicketScanInfo info = scanService.scanBarcode("ABC123");

        assertEquals(101L, info.getOrderId());
        assertEquals(OrderStatus.READY_TO_DELIVER, info.getOrderStatus());
        assertEquals("John Doe", info.getCustomerName());
        assertEquals(5, info.getDockNumber());

        verify(ticketService).getTicketByBarcode("ABC123");
        verify(orderService).getOrder(101L);
        verify(dockService).getDock(5);
    }

    @Test
    void scanBarcode_shouldThrowException_whenTicketAlreadyUsed() {
        ticket.markAsCompleted(); // endedAt != null

        when(ticketService.getTicketByBarcode("ABC123")).thenReturn(ticket);

        assertThrows(PickupTicketException.class, () -> scanService.scanBarcode("ABC123"));

        verify(ticketService).getTicketByBarcode("ABC123");
        verify(orderService, never()).getOrder(any());
        verify(dockService, never()).getDock(anyInt());
    }

    @Test
    void scanBarcode_shouldPropagateException_whenTicketNotFound() {
        when(ticketService.getTicketByBarcode("NOT_FOUND"))
                .thenThrow(PickupTicketException.notFoundWithBarcode("NOT_FOUND"));

        assertThrows(PickupTicketException.class, () -> scanService.scanBarcode("NOT_FOUND"));

        verify(ticketService).getTicketByBarcode("NOT_FOUND");
        verify(orderService, never()).getOrder(any());
        verify(dockService, never()).getDock(anyInt());
    }
}
