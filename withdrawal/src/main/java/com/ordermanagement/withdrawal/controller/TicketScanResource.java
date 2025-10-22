package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.TicketScanService;
import com.ordermanagement.withdrawal.controller.dto.TicketScanInfoDto;
import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("delivery")
public class TicketScanResource {

    private final TicketScanService ticketScanService;

    @GetMapping("/scan/{barcode}")
    public ResponseEntity<TicketScanInfoDto> scanBarcode(@PathVariable String barcode) {
        TicketScanInfo info = ticketScanService.scanBarcode(barcode);

        TicketScanInfoDto dto = TicketScanInfoDto.from(info);
        return ResponseEntity.ok(dto);
    }
}