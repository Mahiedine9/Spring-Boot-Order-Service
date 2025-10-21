package com.ordermanagement.preparation.infra.mappers;

import com.ordermanagement.preparation.domain.model.LockerNumber;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.OrderStatus;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.infra.dao.OrderDao;
import com.ordermanagement.preparation.infra.dao.ProductDao;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderDaoMapper {

    private final ProductDaoMapper productDaoMapper;

    public OrderDao toDao(Order order) {
        if (order == null) return null;

        List<ProductDao> productDaos = order.getProducts() != null
                ? order.getProducts().stream()
                .map(productDaoMapper::toDao)
                .toList()
                : List.of();

        return OrderDao.builder()
                .orderNumber(order.getOrderNumber().getValue())
                .products(productDaos)
                .status(order.getStatus() != null ? order.getStatus().name() : null)
                .lockerNumber(order.getLockerNumber() != null ? order.getLockerNumber().getValue() : null)
                .build();
    }

    public Order toDomain(OrderDao orderDao) {
        if (orderDao == null) return null;

        List<Product> products = orderDao.getProducts() != null
                ? orderDao.getProducts().stream()
                .map(productDaoMapper::toDomain)
                .collect(Collectors.toList())
                : List.of();

        return Order.builder()
                .orderNumber(OrderNumber.from(orderDao.getOrderNumber()))
                .products(products)
                .status(orderDao.getStatus() != null ? OrderStatus.valueOf(orderDao.getStatus()) : null)
                .lockerNumber(orderDao.getLockerNumber() != null ? LockerNumber.from(orderDao.getLockerNumber()) : null)
                .build();
    }
}