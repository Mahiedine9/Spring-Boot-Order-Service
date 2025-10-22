package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.Order;

import java.util.Optional;

public interface OrderRepository {

    Optional<Order> findById(Long id);

    OrderCatalog get();

    void save(OrderCatalog catalog);

    Optional<Order> findOrderByCustomer(Long customerUserId);
}