package com.ordermanagement.preparation.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.NextStorageLevelResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.LockerNumber;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;

@ExtendWith(MockitoExtension.class)
class OrderPreparationResourceTest {

    @Mock
    private OrderPreparationService orderPreparationService;

    @InjectMocks
    private OrderPreparationResource orderPreparationResource;

    private Product product1;
    private Product product2;

    @BeforeEach
    void setUp() {
        product1 = Product.builder()
            .productCode(ProductCode.from("A001"))
            .productLabel("P1")
            .location(Location.of(Aisle.A, Shelf.of(1)))
            .storageLevel(StorageLevel.FROZEN)
            .productQuantity(1)
            .lockerNumber(null)
            .isPicked(false)
            .build();
        product2 = Product.builder()
            .productCode(ProductCode.from("A002"))
            .productLabel("P2")
            .location(Location.of(Aisle.A, Shelf.of(2)))
            .storageLevel(StorageLevel.FROZEN)
            .productQuantity(1)
            .isPicked(false)
            .lockerNumber(null)
            .build();
    }

    @Test
    void testGetOrdersToPrepare() {
        Order order1 = Order.builder().orderNumber(OrderNumber.from(101)).build();
        Order order2 = Order.builder().orderNumber(OrderNumber.from(102)).build();

        when(orderPreparationService.getOrdersToPrepare())
                .thenReturn(List.of(order1, order2));

        var response = orderPreparationResource.getOrdersToPrepare();

        assertThat(response.getOrderNumbers()).containsExactly(101, 102);
        verify(orderPreparationService).getOrdersToPrepare();
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void testStartPreparation() {
        when(orderPreparationService.startPreparation(
                any(OrderNumber.class), any(LockerNumber.class), any(StorageLevel.class)
        )).thenReturn(List.of(product1, product2));

        GetProductsResponse response = orderPreparationResource.startPreparation(101, 1, "FROZEN");

        assertThat(response.products()).hasSize(2);
        assertThat(response.products()).extracting(ProductDto::productCode).containsExactlyInAnyOrder("A001", "A002");
        verify(orderPreparationService).startPreparation(any(), any(), any());
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void testAddProductToLocker() {

        orderPreparationResource.addProductToLocker(101, 1, "A001");

        verify(orderPreparationService).addProductToLocker(
                OrderNumber.from(101),
                LockerNumber.from(1),
                ProductCode.from("A001")
        );
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void testChangeLocker() {
        orderPreparationResource.changeLocker(101, 1);

        verify(orderPreparationService).changeLocker(
                OrderNumber.from(101),
                LockerNumber.from(1)
        );
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void testFinishLocker() {
        when(orderPreparationService.finishLocker(any(LockerNumber.class)))
                .thenReturn(List.of(product1));

        GetProductsResponse response = orderPreparationResource.finishLocker(1);

        assertThat(response.products()).hasSize(1);
        assertThat(response.products().getFirst().productCode()).isEqualTo("A001");
        verify(orderPreparationService).finishLocker(LockerNumber.from(1));
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void testGetRemainingProducts() {
        when(orderPreparationService.getRemainingProducts(any(OrderNumber.class), any(StorageLevel.class)))
                .thenReturn(List.of(product2));

        GetProductsResponse response = orderPreparationResource.getRemainingProducts(101, "FROZEN");

        assertThat(response.products()).hasSize(1);
        assertThat(response.products().getFirst().productCode()).isEqualTo("A002");
        verify(orderPreparationService).getRemainingProducts(OrderNumber.from(101), StorageLevel.FROZEN);
        verifyNoMoreInteractions(orderPreparationService);
    }
    @Test
    void testGetNextStorageLevel() {
        when(orderPreparationService.getNextStorageLevel(OrderNumber.from(101)))
                .thenReturn(StorageLevel.from("FROZEN"));

        NextStorageLevelResponse response = orderPreparationResource.getNextStorageLevel(101);

        assertThat(response.getOrderNumber()).isEqualTo(101);
        assertThat(response.getNextStorageLevel()).isEqualTo(StorageLevel.from("FROZEN"));
        verify(orderPreparationService).getNextStorageLevel(OrderNumber.from(101));
        verifyNoMoreInteractions(orderPreparationService);
    }

    @Test
    void finalizeOrderIfComplete_shouldCallService() {
        orderPreparationResource.finalizeOrderIfComplete(null, 101);

        verify(orderPreparationService).finalizeOrderIfComplete(OrderNumber.from(101), 0L);
        verifyNoMoreInteractions(orderPreparationService);
    }
}
