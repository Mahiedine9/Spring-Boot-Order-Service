package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.component.OrderCatalog;

public interface OrderRepository {

    void save(OrderCatalog orderCatalog);

    OrderCatalog get();

}
