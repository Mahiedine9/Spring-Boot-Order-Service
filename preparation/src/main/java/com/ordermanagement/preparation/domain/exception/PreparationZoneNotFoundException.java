package com.ordermanagement.preparation.domain.exception;

import com.ordermanagement.preparation.domain.model.PreparationZone;

public class PreparationZoneNotFoundException extends RuntimeException {

    public static final String ZONE_NOT_FOUND = "Zone %s introuvable";

    public PreparationZoneNotFoundException(String message) {
        super(message);
    }

    public static PreparationZoneNotFoundException zoneNotFound(PreparationZone preparationZone) {
        return new PreparationZoneNotFoundException(ZONE_NOT_FOUND.formatted(preparationZone));
    }
}
