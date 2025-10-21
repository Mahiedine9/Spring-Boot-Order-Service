package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.ClientException;
import com.ordermanagement.withdrawal.domain.exception.OrderException;
import com.ordermanagement.withdrawal.domain.model.Client;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.port.ClientRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public class CheckInService {

    private final OrderService orderService;
    private final DeliveryDockService deliveryDockService;
    private final PickupTicketService pickupTicketService;
    private final ClientRepository clientRepository;

    @Transactional
    public PickupTicket customerCheckIn(Long customerId) {

        Order order = orderService.findOrderByCustomerId(customerId);

        if (!order.getStatus().isReadyToDeliver()) {
            throw OrderException.notReady(order.getOrderId());
        }

        if (order.hasDockAssigned()) {
            throw OrderException.alreadyAssigned(order.getOrderId());
        }

        DeliveryDock availableDock = deliveryDockService.findAvailableDock();

        availableDock.setAvailable(false);
        deliveryDockService.updateDock(availableDock);

        order.assignDock(availableDock.getNumber());
        // Set order status to PENDING when the client checks in
        order.updateStatus(OrderStatus.PENDING);
        orderService.updateOrder(order);

        String barcode = generateBarcode();

        Client client = clientRepository.findById(customerId)
                .orElseThrow(() -> ClientException.notFound(customerId));

        PickupTicket pickupTicket = PickupTicket.builder()
                .orderId(order.getOrderId())
                .dockNumber(availableDock.getNumber())
                .barcode(barcode)
                .customerNoSnapshot(customerId.toString())
                .customerNameSnapshot(client.getName())
                .createdAt(LocalDateTime.now())
                .build();

        pickupTicketService.createTicket(pickupTicket);

        return pickupTicket;
    }

    private String generateBarcode() {
        String timestamp = LocalDateTime.now().toString()
                .replace(":", "")
                .replace("-", "")
                .replace(".", "")
                .substring(0, 14);
        String uuid = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();
        return "TKT-" + timestamp + "-" + uuid;
    }
}