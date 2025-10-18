package com.ordermanagement.withdrawal.application;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import com.ordermanagement.withdrawal.domain.exception.DeliveryDockException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CheckInService {

    private final DeliveryDockRepository dockRepository;

    public PickupTicket checkinCustomer(String customerNo) {
        User customer = userRepository.findByCustomerNo(customerNo)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerNo));

        if (!customer.isClient()) {
            throw new IllegalArgumentException("User is not a client");
        }

        if (!customer.isActive()) {
            throw new IllegalArgumentException("Customer account is not active");
        }

        ReadyOrder order = orderRepository.findReadyOrderByCustomerUserId(customer.getId())
                .orElseThrow(() -> ReadyOrderException.noOrderForCustomer(customerNo));

        if (!order.isReady()) {
            throw ReadyOrderException.notReady(order.getOrderId());
        }

        if (order.hasDockAssigned()) {
            throw ReadyOrderException.alreadyAssigned(order.getOrderId());
        }

        Dock availableDock = findAvailableDock();

        availableDock.occupy();
        dockRepository.save(availableDock);

        order.assignDock(availableDock.getId());
        order.updateStatus("WAITING_AT_DOCK");
        orderRepository.save(order);

        String barcode = generateBarcode();
        PickupTicket ticket = new PickupTicket(
                order.getOrderId(),
                availableDock.getId(),
                barcode,
                customer.getCustomerNo(),
                customer.getName()
        );

        return ticketRepository.save(ticket);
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
