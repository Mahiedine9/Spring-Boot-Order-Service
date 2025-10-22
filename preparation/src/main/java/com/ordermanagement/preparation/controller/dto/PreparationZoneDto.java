package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PreparationZoneDto {

    private final String name;
    private final Integer number;
    private final Integer capacity;
    private final StorageLevel storageLevel;

    public static PreparationZoneDto from(PreparationZone zone) {
        return PreparationZoneDto.builder()
                .name(zone.getName())
                .number(zone.getNumber())
                .capacity(zone.getCapacity())
                .storageLevel(zone.getStorageLevel())
                .build();
    }
}