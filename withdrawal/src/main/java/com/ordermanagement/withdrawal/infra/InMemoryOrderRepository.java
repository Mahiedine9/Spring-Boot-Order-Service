package com.ordermanagement.withdrawal.infra;

import java.util.Optional;
import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class InMemoryOrderRepository implements OrderRepository {

    private OrderCatalog orderCatalog = OrderCatalog.EMPTY;

    @Override
    public Optional<ReadyOrder> findById(Long id) {
        return orderCatalog.getReadyOrders().stream()
                .filter(order -> order.getOrderId().equals(id))
                .findFirst();
    }

    @Override
    public OrderCatalog get() {
        return orderCatalog;
    }
    
    @Override
    public void save(OrderCatalog catalog) {
        orderCatalog = catalog;
    }

    @Override
    public Optional<ReadyOrder> findReadyOrderByCustomerUserId(Long customerUserId) {
        return orderCatalog.getReadyOrders().stream()
                .filter(order -> order.getCustomerUserId().equals(customerUserId))
                .filter(order -> "READY".equals(order.getStatus()))
                .findFirst();
    }
}