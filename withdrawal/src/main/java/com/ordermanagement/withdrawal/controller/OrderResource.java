package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.OrderService;
import com.ordermanagement.withdrawal.controller.dto.AssignDockResponse;
import com.ordermanagement.withdrawal.controller.dto.GetOrdersResponse;
import com.ordermanagement.withdrawal.controller.dto.OrderDto;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderResource {

    @NonNull
    private final OrderService orderService;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping
    public GetOrdersResponse listOrders() {
        final List<OrderDto> orders = orderService.listOrders().stream()
                .map(OrderDto::from)
                .toList();

        return GetOrdersResponse.builder()
                .orders(orders)
                .build();
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/{orderId}")
    public OrderDto getOrderById(@PathVariable Long orderId) {
        final Order order = orderService.getOrder(orderId);
        return OrderDto.from(order);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/customer/{customerUserId}")
    public OrderDto getOrderByCustomerId(@PathVariable Long customerUserId) {
        final Order order = orderService.findOrderByCustomerId(customerUserId);
        return OrderDto.from(order);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/waiting")
    public GetOrdersResponse listOrdersWaitingAtDock() {
        final List<OrderDto> orders = orderService.listOrdersWaitingAtDock().stream()
                .map(OrderDto::from)
                .toList();

        return GetOrdersResponse.builder()
                .orders(orders)
                .build();
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping("/{orderId}/assign-dock/{dockNumber}")
    public AssignDockResponse assignDock(
            @PathVariable Long orderId,
            @PathVariable Integer dockNumber) {

        orderService.assignDockToOrder(orderId, dockNumber);

        return AssignDockResponse.builder()
                .orderId(orderId)
                .dockNumber(dockNumber)
                .build();
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PutMapping("/{orderId}/status")
    public OrderDto updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        final Order order = orderService.getOrder(orderId);
        order.updateStatus(OrderStatus.from(status));
        orderService.updateOrder(order);

        return OrderDto.from(order);
    }
}