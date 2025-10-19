package com.ordermanagement.withdrawal.adapters.in.controller;

import com.ordermanagement.withdrawal.application.DeliveryValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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