package com.ordermanagement.preparation.controller;

import static org.assertj.core.api.Assertions.assertThat;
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

import com.ordermanagement.preparation.application.OrderPickingService;
import com.ordermanagement.preparation.controller.dto.AislePickingStatusResponse;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;

@ExtendWith(MockitoExtension.class)
class OrderPickingResourceTest {

    @Mock
    private OrderPickingService pickingService;

    @InjectMocks
    private OrderPickingResource pickingResource;

    private Product product1;
    private Product product2;

    @BeforeEach
    void setUp() {
        product1 = Product.builder()
            .productCode(ProductCode.from("A001"))
            .productLabel("P1")
            .location(Location.of(Aisle.A, Shelf.of(1)))
            .storageLevel(StorageLevel.AMBIENT)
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
    void testGeneratePickingList() {

        when(pickingService.generatePickingList()).thenReturn(List.of(product1, product2));

        GetProductsResponse response = pickingResource.generatePickingList();

        assertThat(response.products()).hasSize(2);
        assertThat(response.products()).extracting(ProductDto::productCode)
                .containsExactlyInAnyOrder("A001", "A002");
        verify(pickingService).generatePickingList();
        verifyNoMoreInteractions(pickingService);
    }

    @Test
    void testGetUnfinishedAisles() {
        when(pickingService.getUnfinishedAisles()).thenReturn(List.of(product2));

        GetProductsResponse response = pickingResource.getUnfinishedAisles();

        assertThat(response.products()).hasSize(1);
        assertThat(response.products().getFirst().productCode()).isEqualTo("A002");
        verify(pickingService).getUnfinishedAisles();
        verifyNoMoreInteractions(pickingService);
    }

    @Test
    void testValidateAislePicking() {
        pickingResource.validateAislePicking("A");

        verify(pickingService).validateAislePicking(Aisle.A);
        verifyNoMoreInteractions(pickingService);
    }

    @Test
    void testGetAislePickingStatus() {
        when(pickingService.isPickingComplete(Aisle.A)).thenReturn(true);

        AislePickingStatusResponse response = pickingResource.getAislePickingStatus("A");

        assertThat(response.getAisle()).isEqualTo("A");
        assertThat(response.isComplete()).isTrue();
        verify(pickingService).isPickingComplete(Aisle.A);
        verifyNoMoreInteractions(pickingService);
    }
}

