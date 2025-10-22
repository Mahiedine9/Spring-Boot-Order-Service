package com.ordermanagement.preparation.controller.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.Set;

@Getter
@Builder
public class GetPreparationZonesResponse {
    private final Set<PreparationZoneDto> preparationZones;
}
