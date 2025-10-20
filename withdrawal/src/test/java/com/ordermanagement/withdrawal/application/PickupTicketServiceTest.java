package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.PickupTicketCatalog;
import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.PickupTicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PickupTicketServiceTest {

    private PickupTicketRepository ticketRepository;
    private PickupTicketService service;

    private PickupTicket ticket1;
    private PickupTicket ticket2;

    @BeforeEach
    void setUp() {
        ticketRepository = mock(PickupTicketRepository.class);
        service = new PickupTicketService(ticketRepository);

        ticket1 = PickupTicket.builder()
                .ticketId(1L)
                .orderId(101L)
                .barcode("BARCODE123")
                .dockNumber(1)
                .customerNoSnapshot("CUST001")
                .customerNameSnapshot("John Doe")
                .build();

        ticket2 = PickupTicket.builder()
                .ticketId(2L)
                .orderId(102L)
                .barcode("BARCODE456")
                .dockNumber(2)
                .customerNoSnapshot("CUST002")
                .customerNameSnapshot("Jane Smith")
                .build();

        Set<PickupTicket> tickets = new HashSet<>();
        tickets.add(ticket1);
        tickets.add(ticket2);
        PickupTicketCatalog catalog = PickupTicketCatalog.with(tickets);

        when(ticketRepository.get()).thenReturn(catalog);
    }

    @Test
    void listTickets_shouldReturnAllTickets() {
        Set<PickupTicket> result = service.listTickets();

        assertEquals(2, result.size());
        assertTrue(result.contains(ticket1));
        verify(ticketRepository, times(1)).get();
    }

    @Test
    void getTicket_shouldReturnTicket_whenIdExists() {
        when(ticketRepository.findById(1L)).thenReturn(Optional.of(ticket1));

        PickupTicket result = service.getTicket(1L);

        assertEquals(ticket1, result);
        verify(ticketRepository).findById(1L);
    }

    @Test
    void getTicket_shouldThrowException_whenIdNotFound() {
        when(ticketRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(PickupTicketException.class, () -> service.getTicket(99L));
    }

    @Test
    void createTicket_shouldSaveNewTicket_whenBarcodeNotExists() {
        PickupTicket newTicket = PickupTicket.builder()
                .ticketId(3L)
                .orderId(103L)
                .barcode("BARCODE789")
                .dockNumber(3)
                .customerNoSnapshot("CUST003")
                .customerNameSnapshot("Mike Ross")
                .build();

        when(ticketRepository.findByBarcode("BARCODE789")).thenReturn(Optional.empty());

        service.createTicket(newTicket);

        ArgumentCaptor<PickupTicketCatalog> captor = ArgumentCaptor.forClass(PickupTicketCatalog.class);
        verify(ticketRepository).save(captor.capture());
        assertTrue(captor.getValue().getPickupTickets().contains(newTicket));
    }

    @Test
    void createTicket_shouldThrowException_whenBarcodeAlreadyExists() {
        when(ticketRepository.findByBarcode("BARCODE123")).thenReturn(Optional.of(ticket1));

        PickupTicket duplicate = PickupTicket.builder()
                .ticketId(3L)
                .orderId(103L)
                .barcode("BARCODE123")
                .build();

        assertThrows(PickupTicketException.class, () -> service.createTicket(duplicate));
        verify(ticketRepository, never()).save(any());
    }

    @Test
    void updateTicket_shouldReplaceTicket_whenIdExists() {
        PickupTicket updated = PickupTicket.builder()
                .ticketId(1L)
                .orderId(101L)
                .barcode("BARCODE_UPDATED")
                .dockNumber(10)
                .build();

        service.updateTicket(updated);

        ArgumentCaptor<PickupTicketCatalog> captor = ArgumentCaptor.forClass(PickupTicketCatalog.class);
        verify(ticketRepository).save(captor.capture());

        assertTrue(captor.getValue().getPickupTickets().contains(updated));
        assertEquals(2, captor.getValue().getPickupTickets().size());
    }

    @Test
    void updateTicket_shouldThrowException_whenIdNotFound() {
        PickupTicket updated = PickupTicket.builder()
                .ticketId(999L)
                .orderId(201L)
                .barcode("BARCODE_NEW")
                .build();

        assertThrows(PickupTicketException.class, () -> service.updateTicket(updated));
        verify(ticketRepository, never()).save(any());
    }
}
