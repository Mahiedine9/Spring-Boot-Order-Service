package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class DeliveryValidationService {

    private final PickupTicketService ticketService;
    private final OrderService orderService;
    private final DeliveryDockService dockService;
    private final DeliveryService deliveryService;

    public void validateDelivery(String barcode, Long employeeId) {
        PickupTicket ticket = ticketService.getTicketByBarcode(barcode);

        if (ticket.isCompleted()) {
            throw PickupTicketException.alreadyUsedWithTicketId(ticket.getId());
        }

        ReadyOrder order = orderService.getOrder(ticket.getOrderId());

        DeliveryDock dock = dockService.getDock(ticket.getDockNumber());

        ticket.markAsCompleted();
        ticketService.updateTicket(ticket);

        order.updateStatus("DELIVERED");
        orderService.updateOrder(order);

        DeliveryDock releasedDock = DeliveryDock.builder()
                .number(dock.getNumber())
                .coordinate(dock.getCoordinate())
                .size(dock.getSize())
                .isAvailable(true)
                .build();
        dockService.updateDock(releasedDock);

        Delivery delivery = Delivery.builder()
                .orderId(order.getOrderId())
                .dockId(dock.getNumber().longValue())
                .employeeId(employeeId)
                .deliveredAt(LocalDateTime.now())
                .build();
        deliveryService.createDelivery(delivery);
    }
}