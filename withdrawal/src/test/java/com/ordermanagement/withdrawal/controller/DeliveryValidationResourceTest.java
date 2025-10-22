package com.ordermanagement.withdrawal.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import com.ordermanagement.withdrawal.application.DeliveryValidationService;

@ExtendWith(MockitoExtension.class)
public class DeliveryValidationResourceTest {
    @Mock
    private DeliveryValidationService deliveryValidationService;

    @InjectMocks
    private DeliveryValidationResource deliveryValidationResource;

    @Test
    void testValidateDelivery() {
        String barcode = "barcode";
        Long employeeId = 99L;

        ResponseEntity<Void> response = deliveryValidationResource.validateDelivery(barcode, employeeId);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));

        verify(deliveryValidationService, times(1)).validateDelivery(barcode, employeeId);
        verifyNoMoreInteractions(deliveryValidationService);
    }
}
