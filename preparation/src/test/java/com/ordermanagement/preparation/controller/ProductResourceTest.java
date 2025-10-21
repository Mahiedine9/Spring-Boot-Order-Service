package com.ordermanagement.preparation.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.controller.dto.AssignLocationResponse;
import com.ordermanagement.preparation.controller.dto.AssignStorageLevelResponse;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;

@ExtendWith(MockitoExtension.class)
class ProductResourceTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductResource productResource;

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
    void testGetProductsWithoutLocation() {
        when(productService.findProductsWithoutLocation()).thenReturn(Set.of(product1, product2));

        GetProductsResponse response = productResource.getProductsWithoutLocation();

        assertThat(response.products()).hasSize(2);
        assertThat(response.products()).extracting(ProductDto::productCode)
                .containsExactlyInAnyOrder("A001", "A002");

        verify(productService).findProductsWithoutLocation();
        verifyNoMoreInteractions(productService);
    }

    @Test
    void testGetAllProducts() {
        when(productService.findAllProducts()).thenReturn(Set.of(product1, product2));

        GetProductsResponse response = productResource.getAllProducts();

        assertThat(response.products()).hasSize(2);
        assertThat(response.products()).extracting(ProductDto::productCode)
                .containsExactlyInAnyOrder("A001", "A002");

        verify(productService).findAllProducts();
        verifyNoMoreInteractions(productService);
    }

    @Test
    void assignLocation_shouldCallServiceAndReturnResponse() {
        AssignLocationResponse response = productResource.assignLocation("A001", "L1");

        assertThat(response.productCode()).isEqualTo("A001");
        assertThat(response.location().aisle()).isEqualTo("L");
        assertThat(response.location().shelf()).isEqualTo("1");

        verify(productService).assignLocationToProduct(ProductCode.from("A001"), Location.from("L1"));
        verifyNoMoreInteractions(productService);
    }

    @Test
    void assignStorageLevel_shouldCallServiceAndReturnResponse() {
        AssignStorageLevelResponse response = productResource.assignStorageLevel("A002", "FROZEN");

        assertThat(response.productCode()).isEqualTo("A002");
        assertThat(response.storageLevel()).isEqualTo(StorageLevel.FROZEN);

        verify(productService).assignStorageLevelToProduct(ProductCode.from("A002"), StorageLevel.from("FROZEN"));
        verifyNoMoreInteractions(productService);
    }
}
