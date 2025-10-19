package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.PickupTicketException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.model.TicketScanInfo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TicketScanService {
    private final PickupTicketService ticketService;
    private final OrderService orderService;
    private final DeliveryDockService dockService;

    public TicketScanInfo scanBarcode(String barcode) {
        PickupTicket ticket = ticketService.getTicketByBarcode(barcode);
        
        if (ticket.isCompleted()) {
            throw PickupTicketException.alreadyUsedWithTicketId(ticket.getId());
        }
        
        ReadyOrder order = orderService.getOrder(ticket.getOrderId());
        
        DeliveryDock dock = dockService.getDock(ticket.getDockNumber());
        
        return new TicketScanInfo(
            order.getOrderId(),
            order.getStatus(),
            ticket.getCustomerNameSnapshot(),
            dock.getNumber()
        );
    }
}
