package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class DeliveryValidationService {

    private final PickupTicketService pickupTicketService;
    private final OrderService orderService;
    private final DeliveryDockService deliveryDockService;
    private final DeliveryService deliveryService;

    public void validateDelivery(String barcode, Long employeeId) {
        PickupTicket ticket = pickupTicketService.getTicketByBarcode(barcode);

        if (ticket.isCompleted()) {
            throw PickupTicketException.alreadyUsedWithTicketId(ticket.getTicketId());
        }

        Order order = orderService.getOrder(ticket.getOrderId());

        DeliveryDock dock = deliveryDockService.getDock(ticket.getDockNumber());

        ticket.markAsCompleted();
        pickupTicketService.updateTicket(ticket);

        order.updateStatus(OrderStatus.DELIVERED);
        orderService.updateOrder(order);

        DeliveryDock releasedDock = DeliveryDock.builder()
                .number(dock.getNumber())
                .coordinate(dock.getCoordinate())
                .size(dock.getSize())
                .isAvailable(true)
                .build();

        deliveryDockService.updateDock(releasedDock);

        Delivery delivery = Delivery.builder()
                .orderId(order.getOrderId())
                .dockId(dock.getNumber().longValue())
                .employeeId(employeeId)
                .deliveredAt(LocalDateTime.now())
                .build();

        deliveryService.createDelivery(delivery);
    }
}