package com.ordermanagement.preparation.infra;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;

import java.util.Optional;
import java.util.Set;

public class InMemoryPreparationZoneRepository implements PreparationZoneRepository {

    private PreparationZoneCatalog preparationZoneCatalog = PreparationZoneCatalog.with(Set.of(
            PreparationZone.builder()
                    .name("Zone Courant A")
                    .number(500)
                    .capacity(100)
                    .build(),
            PreparationZone.builder()
                    .name("Zone Frais B")
                    .number(300)
                    .capacity(60)
                    .build(),
            PreparationZone.builder()
                    .name("Zone Surgelés C")
                    .number(303)
                    .capacity(40)
                    .build()
    ));

    @Override
    public void save(PreparationZoneCatalog preparationZoneCatalog) {
        this.preparationZoneCatalog = preparationZoneCatalog;
    }

    @Override
    public PreparationZoneCatalog get() {
        return this.preparationZoneCatalog;
    }

    @Override
    public Optional<PreparationZone> findByNumber(Integer number) {
        // return preparationZoneCatalog.getPreparationZones().stream()
        //        .filter(preparationZone -> location);
        return null;
    }
}
