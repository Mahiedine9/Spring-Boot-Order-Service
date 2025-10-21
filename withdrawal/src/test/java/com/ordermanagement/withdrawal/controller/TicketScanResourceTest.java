package com.ordermanagement.withdrawal.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.ordermanagement.withdrawal.application.TicketScanService;
import com.ordermanagement.withdrawal.controller.dto.TicketScanInfoDto;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;

@ExtendWith(MockitoExtension.class)
class TicketScanResourceTest {

    @Mock
    private TicketScanService ticketScanService;

    @InjectMocks
    private TicketScanResource ticketScanResource;

    @Test
    void testScanBarcode() {
        TicketScanInfo info = TicketScanInfo.builder()
                .orderId(1L)
                .orderStatus(OrderStatus.READY_TO_DELIVER)
                .customerName("Michel")
                .dockNumber(3)
                .build();

        when(ticketScanService.scanBarcode("barcode")).thenReturn(info);

        ResponseEntity<TicketScanInfoDto> response = ticketScanResource.scanBarcode("barcode");
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().orderId()).isEqualTo(1L);
        assertThat(response.getBody().dockNumber()).isEqualTo(3);
        assertThat(response.getBody().customerName()).isEqualTo("Michel");

        verify(ticketScanService, times(1)).scanBarcode("barcode");
        verifyNoMoreInteractions(ticketScanService);
    }
}
