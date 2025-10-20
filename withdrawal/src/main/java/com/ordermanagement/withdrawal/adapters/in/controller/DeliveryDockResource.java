package com.ordermanagement.withdrawal.adapters.in.controller;

import com.ordermanagement.withdrawal.adapters.in.controller.dto.DeliveryDockDTO;
import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("docks")
public class DeliveryDockResource {

    private final DeliveryDockService dockService;

    @GetMapping
    public ResponseEntity<Set<DeliveryDockDTO>> listDocks() {
        Set<DeliveryDock> docks = dockService.listDocks();
        Set<DeliveryDockDTO> dtos = docks.stream()
                .map(DeliveryDockDTO::fromDomain)
                .collect(Collectors.toSet());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{number}")
    public ResponseEntity<DeliveryDockDTO> getDock(@PathVariable Integer number) {
        DeliveryDock dock = dockService.getDock(number);
        return ResponseEntity.ok(DeliveryDockDTO.fromDomain(dock));
    }

    @PostMapping
    public ResponseEntity<Void> createDock(@RequestBody CreateDockRequest request) {
        DeliveryDock dock = DeliveryDock.builder()
                .number(request.getNumber())
                .coordinate(request.getCoordinate())
                .size(request.getSize())
                .isAvailable(true)
                .build();

        dockService.createDock(dock);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{number}")
    public ResponseEntity<Void> updateDock(
            @PathVariable Integer number,
            @RequestBody UpdateDockRequest request) {
        
        DeliveryDock existingDock = dockService.getDock(number);
        
        DeliveryDock updatedDock = DeliveryDock.builder()
                .number(existingDock.getNumber())
                .coordinate(request.getCoordinate() != null ? request.getCoordinate() : existingDock.getCoordinate())
                .size(request.getSize() != null ? request.getSize() : existingDock.getSize())
                .isAvailable(request.getAvailable() != null ? request.getAvailable() : existingDock.isAvailable())
                .build();

        dockService.updateDock(updatedDock);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{number}")
    public ResponseEntity<Void> deleteDock(@PathVariable Integer number) {
        dockService.deleteDock(number);
        return ResponseEntity.noContent().build();
    }
}