package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.controller.dto.GetPreparationZonesResponse;
import com.ordermanagement.preparation.controller.dto.PreparationZoneDto;
import com.ordermanagement.preparation.controller.dto.PreparationZoneResponse;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("/zones")
public class PreparationZoneResource {

    @NonNull
    private final PreparationZoneService preparationZoneService;

    // US: "lister des zones liées à un niveau"
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/level/{storageLevel}")
    public GetPreparationZonesResponse getByLevel(@PathVariable String storageLevel) {
        Set<PreparationZoneDto> zones = preparationZoneService
                .getPreparationZonesByStorageLevel(StorageLevel.from(storageLevel))
                .stream()
                .map(PreparationZoneDto::from)
                .collect(Collectors.toSet());

        return GetPreparationZonesResponse.builder()
                .preparationZones(zones)
                .build();
    }

    // US: "ajouter une zone" (name, number, capacity, level) -- minimaliste via path vars
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{name}/{number}/{capacity}/{storageLevel}")
    public PreparationZoneResponse createPreparationZone(
            @PathVariable String name,
            @PathVariable Integer number,
            @PathVariable Integer capacity,
            @PathVariable String storageLevel) {

        PreparationZone zone = PreparationZone.builder()
                .name(name)
                .number(number)
                .capacity(capacity)
                .storageLevel(StorageLevel.from(storageLevel))
                .build();

        preparationZoneService.createPreparationZone(zone);

        return PreparationZoneResponse.builder()
                .preparationZones(PreparationZoneDto.from(zone))
                .build();
    }

    // US: Modifier une zone par numéro
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{number}/{name}/{capacity}/{storageLevel}")
    public PreparationZoneResponse updatePreparationZone(
            @PathVariable Integer number,
            @PathVariable String name,
            @PathVariable Integer capacity,
            @PathVariable String storageLevel) {

        PreparationZone zone = PreparationZone.builder()
                .name(name)
                .number(number)
                .capacity(capacity)
                .storageLevel(StorageLevel.from(storageLevel))
                .build();

        preparationZoneService.updatePreparationZone(zone);

        return PreparationZoneResponse.builder()
                .preparationZones(PreparationZoneDto.from(zone))
                .build();
    }

    // US: Supprimer une zone par nom
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{name}")
    @ResponseStatus
    public void deletePreparationZone(@PathVariable String name) {
        preparationZoneService.deletePreparationZone(name);
    }
}