package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.infra.dao.OrderDao;
import com.ordermanagement.withdrawal.infra.mappers.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository jpa;

    @Override
    public Optional<Order> findById(Long id) {
        return jpa.findById(id).map(OrderMapper::toDomain);
    }

    @Override
    public OrderCatalog get() {
        Set<Order> orders = jpa.findAll()
                .stream()
                .map(OrderMapper::toDomain)
                .collect(Collectors.toSet());
        return OrderCatalog.with(orders);
    }

    @Override
    public void save(OrderCatalog catalog) {
        Set<OrderDao> entities = catalog.getOrders()
                .stream()
                .map(OrderMapper::toEntity)
                .collect(Collectors.toSet());
        jpa.saveAll(entities);
    }

    @Override
    public Optional<Order> findOrderByCustomer(Long customerUserId) {
        return jpa.findFirstByCustomerUserIdAndStatus(
                        customerUserId, OrderStatus.READY_TO_DELIVER.name())
                .map(OrderMapper::toDomain);
    }
}