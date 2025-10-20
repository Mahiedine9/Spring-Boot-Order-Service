package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.port.ProductRepository;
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
class OrderPickingServiceTest {

    @Mock
    private ProductRepository productRepository;

    private OrderPickingService service;

    private Product pPickedWithLoc;
    private Product pNotPickedWithLoc;
    private Product pNotPickedNoLoc;

    @BeforeEach
    void setUp() {
        service = new OrderPickingService(productRepository);

        pPickedWithLoc = Product.builder()
                .productCode(ProductCode.from("A123"))
                .productLabel("Apple")
                .location(Location.of(Aisle.A, Shelf.of(1)))
                .storageLevel(null)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(true)
                .build();

        pNotPickedWithLoc = Product.builder()
                .productCode(ProductCode.from("B234"))
                .productLabel("Banana")
                .location(Location.of(Aisle.B, Shelf.of(2)))
                .storageLevel(null)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        pNotPickedNoLoc = Product.builder()
                .productCode(ProductCode.from("C345"))
                .productLabel("Cookie")
                .location(null)
                .storageLevel(null)
                .productQuantity(1)
                .lockerNumber(null)
                .isPicked(false)
                .build();
    }

    @Test
    void generatePickingList_returns_only_not_picked_products() {
        when(productRepository.get()).thenReturn(ProductCatalog.with(Set.of(
                pPickedWithLoc, pNotPickedWithLoc, pNotPickedNoLoc
        )));

        List<Product> result = service.generatePickingList();
        assertThat(result).containsExactlyInAnyOrder(pNotPickedWithLoc, pNotPickedNoLoc);
    }

    @Test
    void getUnfinishedAisles_returns_not_picked_products_that_have_location() {
        when(productRepository.get()).thenReturn(ProductCatalog.with(Set.of(
                pPickedWithLoc, pNotPickedWithLoc, pNotPickedNoLoc
        )));

        List<Product> result = service.getUnfinishedAisles();
        assertThat(result).containsExactly(pNotPickedWithLoc);
    }

    @Test
    void validateAislePicking_marks_all_products_in_aisle_as_picked_and_saves() {
        Product a1 = Product.builder()
                .productCode(ProductCode.from("A111"))
                .productLabel("A1")
                .location(Location.of(Aisle.A, Shelf.of(1)))
                .isPicked(false)
                .build();
        Product a2 = Product.builder()
                .productCode(ProductCode.from("A222"))
                .productLabel("A2")
                .location(Location.of(Aisle.A, Shelf.of(2)))
                .isPicked(false)
                .build();

        when(productRepository.findByAisle(Aisle.A)).thenReturn(List.of(a1, a2));

        service.validateAislePicking(Aisle.A);

        ArgumentCaptor<ProductCatalog> captor = ArgumentCaptor.forClass(ProductCatalog.class);
        verify(productRepository).save(captor.capture());

        Set<Product> saved = captor.getValue().getProducts();
        assertThat(saved).hasSize(2);
        assertThat(saved).allSatisfy(p -> {
            assertThat(p.isPicked()).isTrue();
            assertThat(p.getLocation().aisle()).isEqualTo(Aisle.A);
        });
    }

    @Test
    void validateAislePicking_throws_when_no_products_in_aisle() {
        when(productRepository.findByAisle(Aisle.Z)).thenReturn(List.of());

        assertThatThrownBy(() -> service.validateAislePicking(Aisle.Z))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("No products found in aisle");
    }

    @Test
    void isPickingComplete_is_false_then_true_after_all_picked() {
        Product a1 = Product.builder()
                .productCode(ProductCode.from("A111"))
                .location(Location.of(Aisle.A, Shelf.of(1)))
                .isPicked(false)
                .build();
        Product a2 = Product.builder()
                .productCode(ProductCode.from("A222"))
                .location(Location.of(Aisle.A, Shelf.of(2)))
                .isPicked(true)
                .build();

        when(productRepository.findByAisle(Aisle.A)).thenReturn(List.of(a1, a2));
        assertThat(service.isPickingComplete(Aisle.A)).isFalse();

        a1 = a1.withPicked(true);
        when(productRepository.findByAisle(Aisle.A)).thenReturn(List.of(a1, a2));
        assertThat(service.isPickingComplete(Aisle.A)).isTrue();
    }
}
