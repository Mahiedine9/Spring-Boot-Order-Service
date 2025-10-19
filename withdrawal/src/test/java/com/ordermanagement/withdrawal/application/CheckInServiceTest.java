package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.DeliveryDockException;
import com.ordermanagement.withdrawal.domain.exception.ReadyOrderException;
import com.ordermanagement.withdrawal.domain.exception.UserException;
import com.ordermanagement.withdrawal.domain.model.*;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.domain.port.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CheckInServiceTest {

    @Mock
    private DeliveryDockRepository dockRepository;
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private OrderService orderService;
    @Mock
    private DeliveryDockService dockService;
    @Mock
    private PickupTicketService ticketService;

    @InjectMocks
    private CheckInService checkInService;

    private User mockUser;
    private ReadyOrder mockOrder;
    private DeliveryDock mockDock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = User.builder()
                .id(1L)
                .customerNo("C123")
                .login("john")
                .name("John Doe")
                .isActive(true)
                .role(UserRole.CLIENT)
                .build();

        mockOrder = ReadyOrder.builder()
                .orderId(100L)
                .customerUserId(1L)
                .status("READY")
                .build();

        mockDock = DeliveryDock.builder()
                .number(5)
                .isAvailable(true)
                .build();
    }

    @Test
    void shouldCheckinCustomerSuccessfully() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        when(orderRepository.findReadyOrderByCustomerUserId(1L)).thenReturn(Optional.of(mockOrder));
        when(dockRepository.findAvailableDock()).thenReturn(Optional.of(mockDock));

        PickupTicket ticket = checkInService.checkinCustomer("C123");

        assertNotNull(ticket);
        assertEquals(100L, ticket.getOrderId());
        assertEquals(5, ticket.getDockNumber());
        assertEquals("C123", ticket.getCustomerNoSnapshot());

        verify(dockService).updateDock(any(DeliveryDock.class));
        verify(orderService).updateOrder(any(ReadyOrder.class));
        verify(ticketService).createTicket(any(PickupTicket.class));
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.empty());
        assertThrows(UserException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldThrowWhenUserNotClient() {
        mockUser = User.builder()
                .id(1L)
                .customerNo("C123")
                .login("john")
                .isActive(true)
                .role(UserRole.EMPLOYEE)
                .build();

        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        assertThrows(UserException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldThrowWhenUserNotActive() {
        mockUser.setIsActive(false);
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        assertThrows(UserException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldThrowWhenNoOrderFound() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        when(orderRepository.findReadyOrderByCustomerUserId(1L)).thenReturn(Optional.empty());
        assertThrows(ReadyOrderException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldThrowWhenOrderNotReady() {
        mockOrder.updateStatus("PENDING");
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        when(orderRepository.findReadyOrderByCustomerUserId(1L)).thenReturn(Optional.of(mockOrder));
        assertThrows(ReadyOrderException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldThrowWhenNoDockAvailable() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        when(orderRepository.findReadyOrderByCustomerUserId(1L)).thenReturn(Optional.of(mockOrder));
        when(dockRepository.findAvailableDock()).thenReturn(Optional.empty());
        assertThrows(DeliveryDockException.class, () -> checkInService.checkinCustomer("C123"));
    }

    @Test
    void shouldOccupyDockAndAssignOrder() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));
        when(orderRepository.findReadyOrderByCustomerUserId(1L)).thenReturn(Optional.of(mockOrder));
        when(dockRepository.findAvailableDock()).thenReturn(Optional.of(mockDock));

        checkInService.checkinCustomer("C123");

        ArgumentCaptor<ReadyOrder> orderCaptor = ArgumentCaptor.forClass(ReadyOrder.class);
        verify(orderService).updateOrder(orderCaptor.capture());
        ReadyOrder updatedOrder = orderCaptor.getValue();

        assertEquals(5, updatedOrder.getDockNumber());
        assertEquals("WAITING_AT_DOCK", updatedOrder.getStatus());
    }
}
