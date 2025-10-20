package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;

public interface PreparationZoneRepository {

    void save(PreparationZoneCatalog preparationZoneCatalog);

    PreparationZoneCatalog get();

}
