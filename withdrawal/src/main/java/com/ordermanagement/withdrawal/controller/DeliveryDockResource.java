package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.DeliveryDockService;
import com.ordermanagement.withdrawal.controller.dto.CreateDockRequest;
import com.ordermanagement.withdrawal.controller.dto.CreateDockResponse;
import com.ordermanagement.withdrawal.controller.dto.DeliveryDockDto;
import com.ordermanagement.withdrawal.controller.dto.UpdateDockRequest;
import com.ordermanagement.withdrawal.controller.dto.UpdateDockResponse;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("/docks")
public class DeliveryDockResource {

    @NonNull
    private final DeliveryDockService dockService;

    @GetMapping
    public Set<DeliveryDockDto> listDocks() {
        return dockService.listDocks()
                .stream()
                .map(DeliveryDockDto::from)
                .collect(Collectors.toSet());
    }

    @GetMapping("/{number}")
    public DeliveryDockDto getDock(@PathVariable Integer number) {
        DeliveryDock dock = dockService.getDock(number);
        return DeliveryDockDto.from(dock);
    }

    @PostMapping
    public CreateDockResponse createDock(@RequestBody CreateDockRequest request) {
        DeliveryDock dock = DeliveryDock.builder()
                .number(request.getNumber())
                .coordinate(request.getCoordinate())
                .size(request.getSize())
                .isAvailable(true)
                .build();

        dockService.createDock(dock);

        return CreateDockResponse.builder()
                .dockNumber(dock.getNumber())
                .build();
    }

    @PutMapping("/{number}")
    public UpdateDockResponse updateDock(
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

        return UpdateDockResponse.builder()
                .dockNumber(updatedDock.getNumber())
                .coordinate(updatedDock.getCoordinate().toString())
                .size(updatedDock.getSize().toString())
                .available(updatedDock.isAvailable())
                .build();
    }

    @DeleteMapping("/{number}")
    public void deleteDock(@PathVariable Integer number) {
        dockService.deleteDock(number);
    }
}