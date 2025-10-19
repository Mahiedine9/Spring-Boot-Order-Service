package com.ordermanagement.withdrawal.adapters.in.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ordermanagement.withdrawal.adapters.in.controller.dto.ReadyOrderDTO;
import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;

import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RequiredArgsConstructor
@RestController
@RequestMapping("orders")
public class OrderRessource {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<Set<ReadyOrderDTO>> listOrders() {
        Set<ReadyOrder> orders = orderService.listOrders();
        Set<ReadyOrderDTO> dtos = orders.stream()
                .map(ReadyOrderDTO::fromDomain)
                .collect(Collectors.toSet());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ReadyOrderDTO> getOrderById(@PathVariable Long orderId) {
        ReadyOrder order = orderService.getOrder(orderId);
        return ResponseEntity.ok(ReadyOrderDTO.fromDomain(order));
    }

    @GetMapping("/customer/{customerUserId}")
    public ResponseEntity<ReadyOrderDTO> getOrderByCustomerUserId(@PathVariable Long customerUserId) {
        ReadyOrder order = orderService.findReadyOrderByCustomerUserId(customerUserId);
        return ResponseEntity.ok(ReadyOrderDTO.fromDomain(order));
    }

    @GetMapping("/waiting")
    public ResponseEntity<Set<ReadyOrderDTO>> listOrdersWaitingAtDock() {
        Set<ReadyOrder> orders = orderService.listOrdersWaitingAtDock();
        Set<ReadyOrderDTO> dtos = orders.stream()
                .map(ReadyOrderDTO::fromDomain)
                .collect(Collectors.toSet());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/{orderId}/assign-dock/{dockNumber}")
    public ResponseEntity<Void> assignDock(
            @PathVariable Long orderId,
            @PathVariable Integer dockNumber) {
        orderService.assignDockToOrder(orderId, dockNumber);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long orderId, 
            @RequestParam String status) {
        ReadyOrder order = orderService.getOrder(orderId);
        order.updateStatus(status);
        orderService.updateOrder(order);
        return ResponseEntity.ok().build();
    }
}