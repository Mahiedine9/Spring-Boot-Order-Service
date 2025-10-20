package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/zones")
public class PreparationZoneResource {

    @NonNull
    private final PreparationZoneService zoneService;

    // US: "lister des zones liées à un niveau"
    @GetMapping("/level/{storageLevel}")
    public Set<PreparationZone> getByLevel(@PathVariable String storageLevel) {
        return zoneService.getPreparationZonesByStorageLevel(StorageLevel.from(storageLevel));
    }

    // US: "ajouter une zone" (name, number, capacity, level) -- minimaliste via path vars
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{name}/{number}/{capacity}/{storageLevel}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void create(@PathVariable String name,
                       @PathVariable Integer number,
                       @PathVariable Integer capacity,
                       @PathVariable String storageLevel) {
        zoneService.createPreparationZone(PreparationZone.builder()
                .name(name)
                .number(number)
                .capacity(capacity)
                .storageLevel(StorageLevel.from(storageLevel))
                .build());
    }

    // US: "modifier une zone (par numéro)"
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{number}/{name}/{capacity}/{storageLevel}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable Integer number,
                       @PathVariable String name,
                       @PathVariable Integer capacity,
                       @PathVariable String storageLevel) {
        zoneService.updatePreparationZone(PreparationZone.builder()
                .name(name)
                .number(number)
                .capacity(capacity)
                .storageLevel(StorageLevel.from(storageLevel))
                .build());
    }

    // US: "supprimer une zone (par nom)"
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String name) {
        zoneService.deletePreparationZone(name);
    }
}