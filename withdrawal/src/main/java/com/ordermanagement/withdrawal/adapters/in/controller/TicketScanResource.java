package com.ordermanagement.withdrawal.adapters.in.controller;

import com.ordermanagement.withdrawal.adapters.in.controller.dto.TicketScanInfoDTO;
import com.ordermanagement.withdrawal.application.TicketScanService;
import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("delivery")
public class TicketScanResource {

    private final TicketScanService ticketScanService;

    @GetMapping("/scan/{barcode}")
    public ResponseEntity<TicketScanInfoDTO> scanBarcode(@PathVariable String barcode) {
        TicketScanInfo info = ticketScanService.scanBarcode(barcode);
        
        TicketScanInfoDTO dto = TicketScanInfoDTO.fromDomain(info);
        return ResponseEntity.ok(dto);
    }
}