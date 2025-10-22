package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.component.PreparationCatalog;

public interface PreparationRepository {

    PreparationCatalog get();

    void save(PreparationCatalog catalog);
}