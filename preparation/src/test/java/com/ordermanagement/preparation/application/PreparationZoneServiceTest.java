package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.exception.PreparationZoneNotFoundException;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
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
    void delete_preparation_zone_saves_updated_catalog() {
        ArgumentCaptor<PreparationZoneCatalog> catalogArgumentCaptor = ArgumentCaptor.forClass(PreparationZoneCatalog.class);

        preparationZoneService.deletePreparationZone("Zone 1");

        verify(preparationZoneRepository).save(catalogArgumentCaptor.capture());

        Set<PreparationZone> savedZones = catalogArgumentCaptor.getValue().getPreparationZones();
        assertThat(savedZones.stream().noneMatch(zone -> zone.getName().equals("Zone 1"))).isTrue();
    }

    @Test
    void getPreparationZonesByStorageLevel_returns_only_ambient() {
        Set<PreparationZone> result =
                preparationZoneService.getPreparationZonesByStorageLevel(StorageLevel.AMBIENT);

        assertThat(result.stream().map(PreparationZone::getName).toList())
                .containsExactlyInAnyOrder("Zone 1", "Zone 4");
    }

    @Test
    void createPreparationZone_replaces_existing_zone_with_same_name() {
        PreparationZone updated = PreparationZone.builder()
                .name("Zone 2")
                .number(999)
                .capacity(777)
                .storageLevel(StorageLevel.FROZEN)
                .build();

        ArgumentCaptor<PreparationZoneCatalog> captor = ArgumentCaptor.forClass(PreparationZoneCatalog.class);

        preparationZoneService.createPreparationZone(updated);

        verify(preparationZoneRepository).save(captor.capture());
        Set<PreparationZone> saved = captor.getValue().getPreparationZones();

        assertThat(saved.stream().anyMatch(z ->
                z.getName().equals("Zone 2")
                        && z.getNumber().equals(999)
                        && z.getCapacity().equals(777)
                        && z.getStorageLevel() == StorageLevel.FROZEN
        )).isTrue();
    }

    @Test
    void updatePreparationZone_updates_by_number_and_saves() {
        PreparationZone updated = PreparationZone.builder()
                .name("Zone 2 (upd)")
                .number(551) // existe dans le setUp
                .capacity(999)
                .storageLevel(StorageLevel.FROZEN)
                .build();

        ArgumentCaptor<PreparationZoneCatalog> captor = ArgumentCaptor.forClass(PreparationZoneCatalog.class);

        preparationZoneService.updatePreparationZone(updated);

        verify(preparationZoneRepository).save(captor.capture());
        Set<PreparationZone> saved = captor.getValue().getPreparationZones();

        assertThat(saved.stream().anyMatch(z ->
                z.getNumber().equals(551)
                        && z.getName().equals("Zone 2 (upd)")
                        && z.getCapacity().equals(999)
                        && z.getStorageLevel() == StorageLevel.FROZEN
        )).isTrue();
    }

    @Test
    void updatePreparationZone_throws_when_number_not_found() {
        PreparationZone unknown = PreparationZone.builder()
                .name("Zone X")
                .number(9999) // n’existe pas
                .capacity(1)
                .storageLevel(StorageLevel.AMBIENT)
                .build();

        assertThatThrownBy(() -> preparationZoneService.updatePreparationZone(unknown))
                .isInstanceOf(PreparationZoneNotFoundException.class);
    }
}
