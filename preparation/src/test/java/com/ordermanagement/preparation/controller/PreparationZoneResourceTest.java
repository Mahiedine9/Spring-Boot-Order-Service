package com.ordermanagement.preparation.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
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

import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.controller.dto.GetPreparationZonesResponse;
import com.ordermanagement.preparation.controller.dto.PreparationZoneDto;
import com.ordermanagement.preparation.controller.dto.PreparationZoneResponse;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;

@ExtendWith(MockitoExtension.class)
class PreparationZoneResourceTest {

    @Mock
    private PreparationZoneService preparationZoneService;

    @InjectMocks
    private PreparationZoneResource preparationZoneResource;

    private PreparationZone zone1;
    private PreparationZone zone2;

    @BeforeEach
    void setUp() {
        zone1 = PreparationZone.builder()
                .name("ZoneA")
                .number(1)
                .capacity(10)
                .storageLevel(StorageLevel.FROZEN)
                .build();

        zone2 = PreparationZone.builder()
                .name("ZoneB")
                .number(2)
                .capacity(15)
                .storageLevel(StorageLevel.FROZEN)
                .build();
    }

    @Test
    void testGetByLevel() {
        when(preparationZoneService.getPreparationZonesByStorageLevel(StorageLevel.FROZEN))
                .thenReturn(Set.of(zone1, zone2));

        GetPreparationZonesResponse response = preparationZoneResource.getByLevel("FROZEN");

        assertThat(response.getPreparationZones()).hasSize(2);
        assertThat(response.getPreparationZones())
                .extracting(PreparationZoneDto::getName)
                .containsExactlyInAnyOrder("ZoneA", "ZoneB");

        verify(preparationZoneService).getPreparationZonesByStorageLevel(StorageLevel.from("FROZEN"));
        verifyNoMoreInteractions(preparationZoneService);
    }

    @Test
    void testCreatePreparationZone() {
        PreparationZoneResponse response = preparationZoneResource.createPreparationZone(
                "ZoneC", 3, 20, "CHILLED"
        );

        assertThat(response.getPreparationZones().getName()).isEqualTo("ZoneC");
        assertThat(response.getPreparationZones().getNumber()).isEqualTo(3);
        assertThat(response.getPreparationZones().getCapacity()).isEqualTo(20);
        assertThat(response.getPreparationZones().getStorageLevel()).isEqualTo(StorageLevel.CHILLED);

        verify(preparationZoneService).createPreparationZone(any(PreparationZone.class));
        verifyNoMoreInteractions(preparationZoneService);
    }

    @Test
    void testUpdatePreparationZone() {
        PreparationZoneResponse response = preparationZoneResource.updatePreparationZone(
                1, "ZoneA-Updated", 25, "CHILLED"
        );

        assertThat(response.getPreparationZones().getName()).isEqualTo("ZoneA-Updated");
        assertThat(response.getPreparationZones().getNumber()).isEqualTo(1);
        assertThat(response.getPreparationZones().getCapacity()).isEqualTo(25);
        assertThat(response.getPreparationZones().getStorageLevel()).isEqualTo(StorageLevel.CHILLED);

        verify(preparationZoneService).updatePreparationZone(any(PreparationZone.class));
        verifyNoMoreInteractions(preparationZoneService);
    }

    @Test
    void testDeletePreparationZone() {
        preparationZoneResource.deletePreparationZone("ZoneA");

        verify(preparationZoneService).deletePreparationZone("ZoneA");
        verifyNoMoreInteractions(preparationZoneService);
    }
}
