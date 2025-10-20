package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.exception.PreparationZoneNotFoundException;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class PreparationZoneService {

    private final PreparationZoneRepository preparationZoneRepository;

    public void createPreparationZone(PreparationZone preparationZone) {
        PreparationZoneCatalog currentPreparationZones = preparationZoneRepository.get();

        Set<PreparationZone> updatedProducts = currentPreparationZones.getPreparationZones().stream()
                .map(existing -> Objects.equals(existing.getName(), preparationZone.getName())
                        ? preparationZone
                        : existing)
                .collect(Collectors.toSet());

        preparationZoneRepository.save(PreparationZoneCatalog.with(updatedProducts));
    }

    public void updatePreparationZone(PreparationZone updatedZone) {
        PreparationZoneCatalog currentCatalog = preparationZoneRepository.get();

        boolean exists = currentCatalog.getPreparationZones().stream()
                .anyMatch(zone -> zone.getNumber().equals(updatedZone.getNumber()));

        if (!exists) {
            throw PreparationZoneNotFoundException.zoneNotFound(updatedZone);
        }

        Set<PreparationZone> updatedZones = currentCatalog.getPreparationZones().stream()
                .map(zone -> zone.getNumber().equals(updatedZone.getNumber()) ? updatedZone : zone)
                .collect(Collectors.toSet());

        preparationZoneRepository.save(PreparationZoneCatalog.with(updatedZones));
    }

    public void deletePreparationZone(String zoneName) {
        PreparationZoneCatalog preparationZoneCatalog = preparationZoneRepository.get();

        Set<PreparationZone> preparationZones = preparationZoneCatalog.getPreparationZones().stream()
                .filter(zone -> !Objects.equals(zone.getName(), zoneName))
                .collect(Collectors.toSet());

        preparationZoneRepository.save(PreparationZoneCatalog.with(preparationZones));
    }

    public Set<PreparationZone> getPreparationZonesByStorageLevel(StorageLevel storageLevel) {
        PreparationZoneCatalog catalog = preparationZoneRepository.get();
        return catalog.getPreparationZones().stream()
                .filter(zone -> Objects.equals(zone.getStorageLevel(), storageLevel))
                .collect(Collectors.toSet());
    }
}
