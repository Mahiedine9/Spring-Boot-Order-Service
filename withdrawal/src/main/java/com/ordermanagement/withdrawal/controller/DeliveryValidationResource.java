package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.DeliveryValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("delivery")
public class DeliveryValidationResource {

    private final DeliveryValidationService deliveryValidationService;

    @PostMapping("/validate/{barcode}/{employeeId}")
    public ResponseEntity<Void> validateDelivery(
            @PathVariable String barcode,
            @PathVariable Long employeeId) {
        deliveryValidationService.validateDelivery(barcode, employeeId);
        return ResponseEntity.ok().build();
    }
}