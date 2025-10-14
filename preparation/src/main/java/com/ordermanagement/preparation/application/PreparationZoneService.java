package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class PreparationZoneService {

    private final PreparationZoneRepository preparationZoneRepository;

    public void createPreparationZone(PreparationZone preparationZone) {
        PreparationZoneCatalog currentPreparationZones = preparationZoneRepository.get();

        Set<PreparationZone> updatedProducts = currentPreparationZones.getPreparationZones().stream()
                .map(existing -> existing.getName().equals(preparationZone.getName())
                        ? preparationZone
                        : existing)
                .collect(Collectors.toSet());

        preparationZoneRepository.save(PreparationZoneCatalog.with(updatedProducts));
    }
}
