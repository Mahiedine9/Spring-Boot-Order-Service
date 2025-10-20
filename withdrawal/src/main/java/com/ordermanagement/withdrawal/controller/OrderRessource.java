package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.controller.dto.ReadyOrderDto;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("orders")
public class OrderRessource {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<Set<ReadyOrderDto>> listOrders() {
        Set<Order> orders = orderService.listOrders();
        Set<ReadyOrderDto> dtos = orders.stream()
                .map(ReadyOrderDto::from)
                .collect(Collectors.toSet());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ReadyOrderDto> getOrderById(@PathVariable Long orderId) {
        Order order = orderService.getOrder(orderId);
        return ResponseEntity.ok(ReadyOrderDto.from(order));
    }

    @GetMapping("/customer/{customerUserId}")
    public ResponseEntity<ReadyOrderDto> getOrderByCustomerUserId(@PathVariable Long customerUserId) {
        Order order = orderService.findOrderByCustomerId(customerUserId);
        return ResponseEntity.ok(ReadyOrderDto.from(order));
    }

    @GetMapping("/waiting")
    public ResponseEntity<Set<ReadyOrderDto>> listOrdersWaitingAtDock() {
        Set<Order> orders = orderService.listOrdersWaitingAtDock();
        Set<ReadyOrderDto> dtos = orders.stream()
                .map(ReadyOrderDto::from)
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
        Order order = orderService.getOrder(orderId);
        order.updateStatus(OrderStatus.from(status));
        orderService.updateOrder(order);
        return ResponseEntity.ok().build();
    }
}