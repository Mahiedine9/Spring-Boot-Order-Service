package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.model.PreparationZone;

import java.util.Optional;

public interface PreparationZoneRepository {
    void save(PreparationZoneCatalog preparationZoneCatalog);

    PreparationZoneCatalog get();

    Optional<PreparationZone> findByNumber(Integer number);
}
