package com.ordermanagement.withdrawal.domain.port;

import java.util.Optional;
import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.ReadyOrder;

public interface OrderRepository {

    Optional<ReadyOrder> findById(Long id);

    OrderCatalog get();

    void save(OrderCatalog catalog);
    
    Optional<ReadyOrder> findReadyOrderByCustomerUserId(Long customerUserId);
}