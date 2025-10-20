// java
package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.event.ProductEvent;
import com.ordermanagement.preparation.domain.event.ProductLocationAssigned;
import com.ordermanagement.preparation.domain.exception.ProductServiceException;
import com.ordermanagement.preparation.domain.model.*;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryProductRepository;
import com.ordermanagement.preparation.infra.ProductEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    private ProductRepository productRepository;

    @Mock private ProductEventPublisher productEventPublisher;

    private ProductService service;

    private Product pA, pB;
    private ProductCode codeA, codeB;

    @BeforeEach
    void setUp() {
        codeA = ProductCode.from("A123");
        codeB = ProductCode.from("B234");

        pA = Product.builder()
                .productCode(codeA)
                .productLabel("Apple")
                .location(null)
                .storageLevel(StorageLevel.AMBIENT)
                .productQuantity(3)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        pB = Product.builder()
                .productCode(codeB)
                .productLabel("Banana")
                .location(Location.of(Aisle.B, Shelf.of(2)))
                .storageLevel(StorageLevel.CHILLED)
                .productQuantity(2)
                .lockerNumber(null)
                .isPicked(false)
                .build();

        InMemoryProductRepository inMem = new InMemoryProductRepository();
        inMem.save(ProductCatalog.with(Set.of(pA, pB)));
        productRepository = inMem;

        service = new ProductService(productRepository, productEventPublisher);
    }

    @Test
    void assignLocationToProduct_sets_location_saves_catalog_and_publishes_event() {
        Location newLocation = Location.of(Aisle.A, Shelf.of(5));

        ArgumentCaptor<ProductEvent>   eventCaptor   = ArgumentCaptor.forClass(ProductEvent.class);

        service.assignLocationToProduct(codeA, newLocation);

        verify(productEventPublisher).publish(eventCaptor.capture());
        ProductEvent evt = eventCaptor.getValue();
        assertThat(evt).isInstanceOf(ProductLocationAssigned.class);
        ProductLocationAssigned pla = (ProductLocationAssigned) evt;
        assertThat(pla.getProduct()).isEqualTo(pA);

        Set<Product> saved = productRepository.get().getProducts();
        assertThat(saved).contains(pA, pB);
        assertThat(pA.getLocation()).isEqualTo(newLocation);
    }

    @Test
    void assignLocationToProduct_throws_when_location_already_used() {
        Location conflict = pB.getLocation();
        assertThat(conflict).isNotNull();

        assertThatThrownBy(() -> service.assignLocationToProduct(codeA, conflict))
                .isInstanceOf(ProductServiceException.class);
    }

    @Test
    void assignLocationToProduct_throws_when_product_not_found() {
        ProductCode unknown = ProductCode.from("C345");
        Location anywhere = Location.of(Aisle.C, Shelf.of(3));

        assertThatThrownBy(() -> service.assignLocationToProduct(unknown, anywhere))
                .isInstanceOf(ProductServiceException.class);
    }

    @Test
    void assignStorageLevelToProduct_sets_level_and_saves_catalog() {
        StorageLevel newLevel = StorageLevel.FROZEN;

        service.assignStorageLevelToProduct(codeB, newLevel);

        assertThat(pB.getStorageLevel()).isEqualTo(newLevel);
        assertThat(productRepository.get().getProducts()).contains(pA, pB);
    }

    @Test
    void findProductsWithoutLocation_returns_only_products_without_location() {
        Set<Product> result = service.findProductsWithoutLocation();
        assertThat(result).containsExactly(pA);
    }

    @Test
    void findAllProducts_returns_all_products() {
        Set<Product> result = service.findAllProducts();
        assertThat(result).containsExactlyInAnyOrder(pA, pB);
    }
}
