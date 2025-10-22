package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.OrderCatalog;
import com.ordermanagement.preparation.component.PreparationCatalog;
import com.ordermanagement.preparation.domain.event.OrderReadyEvent;
import com.ordermanagement.preparation.domain.model.*;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import com.ordermanagement.preparation.domain.port.PreparationRepository;
import com.ordermanagement.preparation.infra.OrderReadyEventPublisher;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderPreparationService {

    private final OrderRepository orderRepository;
    private final OrderReadyEventPublisher orderReadyEventPublisher;
    private final PreparationRepository preparationRepository;

    public List<Order> getOrdersToPrepare() {
        return orderRepository.get().getOrders().stream()
                .filter(order -> Objects.equals(order.getStatus(), OrderStatus.PENDING))
                .toList();
    }

    public List<Product> startPreparation(OrderNumber orderNumber, LockerNumber lockerNumber, StorageLevel storageLevel) {
        OrderCatalog currentCatalog = orderRepository.get();

        Order targetOrder = currentCatalog.getOrders().stream()
                .filter(order -> order.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        if (targetOrder.getLockerNumber() == null || !targetOrder.getLockerNumber().equals(lockerNumber)) {
            targetOrder.setLockerNumber(lockerNumber);
        }

        return targetOrder.getProducts().stream()
                .filter(product -> Objects.equals(product.getStorageLevel(), storageLevel) && !product.isPicked())
                .toList();
    }

    public void addProductToLocker(OrderNumber orderNumber, LockerNumber lockerNumber, ProductCode productCode) {
        OrderCatalog currentCatalog = orderRepository.get();

        Order targetOrder = currentCatalog.getOrders().stream()
                .filter(order -> order.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        Product targetProduct = targetOrder.getProducts().stream()
                .filter(product -> product.getProductCode().equals(productCode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product not found in order: " + productCode));

        targetOrder.setLockerNumber(lockerNumber);
        targetProduct.setLockerNumber(lockerNumber.getValue());
        targetProduct.setPicked(true);

        saveUpdatedOrder(targetOrder, currentCatalog);
    }

    public List<Product> finishLocker(LockerNumber lockerNumber) {
        OrderCatalog catalog = orderRepository.get();

        catalog.getOrders().stream()
                .filter(order -> lockerNumber.equals(order.getLockerNumber()))
                .forEach(order -> order.getProducts().forEach(p -> p.setPicked(true)));

        orderRepository.save(catalog);

        return catalog.getOrders().stream()
                .flatMap(o -> o.getProducts().stream())
                .filter(p -> !p.isPicked())
                .toList();
    }

    public void changeLocker(OrderNumber orderNumber, LockerNumber newLockerNumber) {
        OrderCatalog currentCatalog = orderRepository.get();

        Order targetOrder = currentCatalog.getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        targetOrder.setLockerNumber(newLockerNumber);
        saveUpdatedOrder(targetOrder, currentCatalog);
    }

    public void finalizeOrderIfComplete(OrderNumber orderNumber, Long employeeId) {
        OrderCatalog currentCatalog = orderRepository.get();

        Order order = currentCatalog.getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        boolean allPicked = order.getProducts().stream().allMatch(Product::isPicked);

        if (allPicked) {
            order.setStatus(OrderStatus.READY_TO_DELIVER);

            Preparation preparation = Preparation.builder()
                .id(null)
                .orderId(order.getOrderNumber().getValue())
                .employeeId(employeeId)
                .prepareAt(LocalDateTime.now())
                .build();
        
            preparationRepository.save(PreparationCatalog.with(Set.of(preparation)));
            
            orderReadyEventPublisher.publish(
                    OrderReadyEvent.builder()
                            .orderNumber(order.getOrderNumber().getValue())
                            .readyAt(LocalDateTime.now())
                            .build()
            );
        }

        saveUpdatedOrder(order, currentCatalog);
    }

    public List<Product> getRemainingProducts(OrderNumber orderNumber, StorageLevel storageLevel) {
        Order order = orderRepository.get().getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        return order.getProducts().stream()
                .filter(p -> !p.isPicked() && p.getStorageLevel() == storageLevel)
                .toList();
    }

    public StorageLevel getNextStorageLevel(OrderNumber orderNumber) {
        Order order = orderRepository.get().getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(orderNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNumber));

        return order.getProducts().stream()
                .filter(p -> !p.isPicked())
                .map(Product::getStorageLevel)
                .distinct().min(Comparator.comparingInt(StorageLevel::getPriority))
                .orElseThrow(() -> new IllegalStateException("No remaining products"));
    }

    private void saveUpdatedOrder(Order targetOrder, OrderCatalog catalog) {
        Set<Order> updatedOrders = catalog.getOrders().stream()
                .map(o -> o.getOrderNumber().equals(targetOrder.getOrderNumber()) ? targetOrder : o)
                .collect(Collectors.toSet());
        orderRepository.save(OrderCatalog.with(updatedOrders));
    }
}