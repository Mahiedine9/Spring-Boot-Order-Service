package com.ordermanagement.withdrawal.application;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import com.ordermanagement.withdrawal.domain.exception.DeliveryDockException;
import com.ordermanagement.withdrawal.domain.exception.ReadyOrderException;
import com.ordermanagement.withdrawal.domain.exception.UserException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.domain.port.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CheckInService {

    private final DeliveryDockRepository dockRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderService orderService;
    private final DeliveryDockService dockService;
    private final PickupTicketService ticketService;

    public PickupTicket checkinCustomer(String customerNo) {
        User customer = userRepository.findByCustomerNo(customerNo)
                .orElseThrow(() -> UserException.notFoundByCustomerNo(customerNo));

        if (!customer.isClient()) {
            throw UserException.notAClient(customer.getLogin());
        }

        if (!customer.isActive()) {
            throw UserException.notActive(customer.getLogin());
        }

        ReadyOrder order = orderRepository.findReadyOrderByCustomerUserId(customer.getId())
                .orElseThrow(() -> ReadyOrderException.noOrderForCustomer(customerNo));

        if (!order.isReady()) {
            throw ReadyOrderException.notReady(order.getOrderId());
        }

        if (order.hasDockAssigned()) {
            throw ReadyOrderException.alreadyAssigned(order.getOrderId());
        }

        DeliveryDock availableDock = findAvailableDock();

        availableDock.setAvailable(false);
        dockService.updateDock(availableDock);

        order.assignDock(availableDock.getNumber());
        order.updateStatus("WAITING_AT_DOCK");
        orderService.updateOrder(order);

        String barcode = generateBarcode();
        PickupTicket ticket = PickupTicket.builder()
                .orderId(order.getOrderId())
                .dockNumber(availableDock.getNumber())
                .barcode(barcode)
                .customerNoSnapshot(customer.getCustomerNo())
                .customerNameSnapshot(customer.getName())
                .createdAt(LocalDateTime.now())
                .build();
        ticketService.createTicket(ticket);

        return ticket;
    }

    private DeliveryDock findAvailableDock() {
        Optional<DeliveryDock> dockOpt = dockRepository.findAvailableDock();
        if (dockOpt.isEmpty()) {
            throw DeliveryDockException.noAvailableDock();
        }
        return dockOpt.get();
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