package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.component.OrderCatalog;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.OrderStatus;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.port.OrderRepository;

import java.util.List;
import java.util.Set;

public class InMemoryOrderRepository implements OrderRepository {

    private OrderCatalog orderCatalog = OrderCatalog.with(Set.of(
            Order.builder()
                    .orderNumber(OrderNumber.from(5023))
                    .products(List.of(
                            Product.builder()
                                    .productCode(ProductCode.from("A001"))
                                    .build(),
                            Product.builder()
                                    .productCode(ProductCode.from("A501"))
                                    .build()))
                    .status(OrderStatus.PENDING)
                    .build(),
            Order.builder()
                    .orderNumber(OrderNumber.from(5033))
                    .products(List.of(
                            Product.builder()
                                    .productCode(ProductCode.from("A031"))
                                    .build(),
                            Product.builder()
                                    .productCode(ProductCode.from("A301"))
                                    .build()))
                    .status(OrderStatus.READY_TO_DELIVER)
                    .build())
    );

    @Override
    public void save(OrderCatalog orderCatalog) {
        this.orderCatalog = orderCatalog;
    }

    @Override
    public OrderCatalog get() {
        return this.orderCatalog;
    }
}
