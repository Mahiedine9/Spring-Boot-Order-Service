package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.OrderCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.LockerNumber;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.OrderStatus;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import com.ordermanagement.preparation.domain.port.PreparationRepository;
import com.ordermanagement.preparation.infra.OrderReadyEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderPreparationServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock 
    private PreparationRepository preparationRepository;

    private OrderPreparationService service;

    @Mock
    private OrderReadyEventPublisher orderReadyEventPublisher;

    private Order order;
    private OrderNumber orderNumber;
    private LockerNumber locker5;
    private LockerNumber locker9;

    private Product pAmbientNotPicked;
    private Product pChilledNotPicked;
    private Product pFrozenNotPicked;

    @BeforeEach
    void setUp() {
        service = new OrderPreparationService(orderRepository, orderReadyEventPublisher, preparationRepository);

        orderNumber = OrderNumber.from(101);
        locker5 = LockerNumber.from(5);
        locker9 = LockerNumber.from(9);

        pAmbientNotPicked = Product.builder()
                .productCode(ProductCode.from("A123"))
                .productLabel("Apple")
                .location(Location.of(Aisle.A, Shelf.of(1)))
                .storageLevel(StorageLevel.AMBIENT)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        pChilledNotPicked = Product.builder()
                .productCode(ProductCode.from("B234"))
                .productLabel("Milk")
                .location(Location.of(Aisle.B, Shelf.of(2)))
                .storageLevel(StorageLevel.CHILLED)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        Product pChilledPicked = Product.builder()
                .productCode(ProductCode.from("C345"))
                .productLabel("Yogurt")
                .location(Location.of(Aisle.C, Shelf.of(3)))
                .storageLevel(StorageLevel.CHILLED)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(true)
                .build();

        pFrozenNotPicked = Product.builder()
                .productCode(ProductCode.from("D456"))
                .productLabel("Ice cream")
                .location(Location.of(Aisle.D, Shelf.of(4)))
                .storageLevel(StorageLevel.FROZEN)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        order = Order.builder()
                .orderNumber(orderNumber)
                .products(List.of(pAmbientNotPicked, pChilledNotPicked, pChilledPicked, pFrozenNotPicked))
                .status(OrderStatus.PENDING)
                .lockerNumber(null)
                .build();

        when(orderRepository.get()).thenReturn(OrderCatalog.with(Set.of(order)));
    }

    @Test
    void startPreparation_assigns_locker_if_needed_and_returns_non_picked_of_level() {
        List<Product> result = service.startPreparation(orderNumber, locker5, StorageLevel.CHILLED);

        assertThat(result).containsExactly(pChilledNotPicked);
        assertThat(order.getLockerNumber()).isEqualTo(locker5);
    }

    @Test
    void addProductToLocker_sets_order_locker_sets_product_locker_and_saves() {
        service.addProductToLocker(orderNumber, locker9, ProductCode.from("A123"));

        assertThat(pAmbientNotPicked.getLockerNumber()).isEqualTo(locker9.getValue());
        assertThat(order.getLockerNumber()).isEqualTo(locker9);

        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());
        Set<Order> saved = catalogCaptor.getValue().getOrders();
        assertThat(saved).contains(order);
    }

    @Test
    void changeLocker_updates_order_locker_and_saves() {
        order.setLockerNumber(locker5);

        service.changeLocker(orderNumber, locker9);

        assertThat(order.getLockerNumber()).isEqualTo(locker9);
        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());
        assertThat(catalogCaptor.getValue().getOrders()).contains(order);
    }

    @Test
    void finalizeOrderIfComplete_sets_ready_status_when_all_picked() {
        pAmbientNotPicked.setPicked(true);
        pChilledNotPicked.setPicked(true);
        pFrozenNotPicked.setPicked(true);

        service.finalizeOrderIfComplete(orderNumber, 1L);

        assertThat(order.getStatus()).isEqualTo(OrderStatus.READY_TO_DELIVER);
        ArgumentCaptor<OrderCatalog> catalogCaptor = ArgumentCaptor.forClass(OrderCatalog.class);
        verify(orderRepository).save(catalogCaptor.capture());
        assertThat(catalogCaptor.getValue().getOrders()).contains(order);
    }

    @Test
    void getNextStorageLevel_returns_lowest_priority_among_non_picked() {
        StorageLevel next = service.getNextStorageLevel(orderNumber);
        assertThat(next).isEqualTo(StorageLevel.AMBIENT);
    }

    @Test
    void getNextStorageLevel_throws_when_no_remaining_products() {
        pAmbientNotPicked.setPicked(true);
        pChilledNotPicked.setPicked(true);
        pFrozenNotPicked.setPicked(true);

        assertThatThrownBy(() -> service.getNextStorageLevel(orderNumber))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("No remaining products");
    }

    @Test
    void getRemainingProducts_filters_by_level_and_non_picked() {
        List<Product> remainingChilled = service.getRemainingProducts(orderNumber, StorageLevel.CHILLED);
        assertThat(remainingChilled).containsExactly(pChilledNotPicked);
    }

    @Test
    void getOrdersToPrepare_returns_only_pending_orders() {
        Order pending2 = Order.builder()
                .orderNumber(OrderNumber.from(202))
                .products(List.of())
                .status(OrderStatus.PENDING)
                .lockerNumber(null)
                .build();

        Order ready = Order.builder()
                .orderNumber(OrderNumber.from(303))
                .products(List.of())
                .status(OrderStatus.READY_TO_DELIVER)
                .lockerNumber(null)
                .build();

        when(orderRepository.get()).thenReturn(OrderCatalog.with(Set.of(order, pending2, ready)));

        List<Order> toPrepare = service.getOrdersToPrepare();

        assertThat(toPrepare).containsExactlyInAnyOrder(order, pending2);
    }

    @Test
    void finishLocker_marks_all_products_of_locker_as_picked_and_returns_remaining_unpicked() {
        order.setLockerNumber(locker5);

        assertThat(order.getProducts().stream().anyMatch(p -> !p.isPicked())).isTrue();

        List<Product> remaining = service.finishLocker(locker5);

        assertThat(order.getProducts()).allMatch(Product::isPicked);

        verify(orderRepository).save(orderRepository.get());

        assertThat(remaining).isEmpty();
    }
}
