package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.component.OrderCatalog;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import com.ordermanagement.preparation.infra.dao.OrderDao;
import com.ordermanagement.preparation.infra.mappers.OrderDaoMapper;
import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class JpaOrderRepositoryAdapter implements OrderRepository {

    private final JpaOrderRepository jpaOrderRepository;
    private final OrderDaoMapper orderDaoMapper;

    @Override
    public void save(OrderCatalog orderCatalog) {
        Set<OrderDao> orderDaos = orderCatalog.getOrders().stream()
                .map(orderDaoMapper::toDao)
                .collect(Collectors.toSet());

        jpaOrderRepository.deleteAll();
        jpaOrderRepository.saveAll(orderDaos);
    }

    @Override
    public OrderCatalog get() {
        Set<Order> orders = jpaOrderRepository.findAll().stream()
                .map(orderDaoMapper::toDomain)
                .collect(Collectors.toSet());
        return OrderCatalog.with(orders);
    }
}