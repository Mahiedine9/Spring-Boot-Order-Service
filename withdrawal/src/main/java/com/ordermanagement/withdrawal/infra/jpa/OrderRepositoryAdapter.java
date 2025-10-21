package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.component.OrderCatalog;
import com.ordermanagement.withdrawal.domain.model.Order;
import com.ordermanagement.withdrawal.domain.model.OrderStatus;
import com.ordermanagement.withdrawal.domain.port.OrderRepository;
import com.ordermanagement.withdrawal.infra.dao.OrderDao;
import com.ordermanagement.withdrawal.infra.mappers.OrderDaoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository orderJpaRepository;
    private final OrderDaoMapper orderDaoMapper;

    @Override
    public Optional<Order> findById(Long id) {
        return orderJpaRepository.findById(id).map(orderDaoMapper::toDomain);
    }

    @Override
    public OrderCatalog get() {
        Set<Order> orders = orderJpaRepository.findAll()
                .stream()
                .map(orderDaoMapper::toDomain)
                .collect(Collectors.toSet());
        return OrderCatalog.with(orders);
    }

    @Override
    public void save(OrderCatalog catalog) {
        Set<OrderDao> entities = catalog.getOrders()
                .stream()
                .map(orderDaoMapper::toDao)
                .collect(Collectors.toSet());
        orderJpaRepository.saveAll(entities);
    }

    @Override
    public Optional<Order> findOrderByCustomer(Long customerUserId) {
        return orderJpaRepository.findFirstByCustomerUserIdAndStatus(
                        customerUserId, OrderStatus.READY_TO_DELIVER.name())
                .map(orderDaoMapper::toDomain);
    }
}