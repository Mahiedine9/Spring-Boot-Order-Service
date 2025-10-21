package com.ordermanagement.withdrawal.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.ordermanagement.withdrawal.application.CheckInService;
import com.ordermanagement.withdrawal.controller.dto.PickupTicketDto;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;

@ExtendWith(MockitoExtension.class)
public class CheckInResourceTest {

    @Mock
    private CheckInService checkInService;

    @InjectMocks
    private CheckInResource checkInResource;

    private PickupTicket pickupTicket;

    @BeforeEach
    void setUp() {
        pickupTicket = PickupTicket.builder()
                .ticketId(1L)
                .orderId(1L)
                .dockNumber(null)
                .barcode("barcode")
                .customerNoSnapshot("42L")
                .customerNameSnapshot("Michel")
                .createdAt(LocalDateTime.now())
                .endedAt(null)
                .build();
    }

    @Test
    void testCheckIn() {
        Long customerNo = 42L;
        when(checkInService.customerCheckIn(customerNo)).thenReturn(pickupTicket);

        ResponseEntity<PickupTicketDto> response = checkInResource.checkIn(customerNo);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().barcode()).isEqualTo("barcode");
        assertThat(response.getBody().customerName()).isEqualTo("Michel");

        verify(checkInService, times(1)).customerCheckIn(customerNo);
        verifyNoMoreInteractions(checkInService);
    }
}
