package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PreparationZoneServiceTest {

    @Mock
    private PreparationZoneRepository preparationZoneRepository;

    private PreparationZoneService preparationZoneService;

    @BeforeEach
    void setUp() {
        when(preparationZoneRepository.get()).thenReturn(
                PreparationZoneCatalog.with(Set.of(
                        PreparationZone.builder()
                                .name("Zone 1")
                                .number(501)
                                .capacity(600)
                                .storageLevel(StorageLevel.AMBIENT)
                                .build(),
                        PreparationZone.builder()
                                .name("Zone 2")
                                .number(551)
                                .capacity(630)
                                .storageLevel(StorageLevel.CHILLED)
                                .build(),
                        PreparationZone.builder()
                                .name("Zone 3")
                                .number(531)
                                .capacity(620)
                                .storageLevel(StorageLevel.FROZEN)
                                .build(),
                        PreparationZone.builder()
                                .name("Zone 4")
                                .number(541)
                                .capacity(660)
                                .storageLevel(StorageLevel.AMBIENT)
                                .build()
                ))
        );

        preparationZoneService = new PreparationZoneService(preparationZoneRepository);
    }

    @Test
    void delete_preparation_zone_saves_updated_catalog() { // TODO : reverify with endpoint
        ArgumentCaptor<PreparationZoneCatalog> catalogArgumentCaptor = ArgumentCaptor.forClass(PreparationZoneCatalog.class);

        // When
        preparationZoneService.deletePreparationZone("Zone 1");

        // Then
        verify(preparationZoneRepository).save(catalogArgumentCaptor.capture());

        Set<PreparationZone> savedZones = catalogArgumentCaptor.getValue().getPreparationZones();
        assertThat(savedZones.stream().noneMatch(zone -> zone.getName().equals("Zone 1"))).isTrue();
    }
}