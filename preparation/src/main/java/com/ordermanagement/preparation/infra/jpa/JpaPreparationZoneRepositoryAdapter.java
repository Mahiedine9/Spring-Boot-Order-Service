package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import com.ordermanagement.preparation.infra.dao.PreparationZoneDao;
import com.ordermanagement.preparation.infra.mappers.PreparationZoneDaoMapper;
import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class JpaPreparationZoneRepositoryAdapter implements PreparationZoneRepository {

    private final JpaPreparationZoneRepository jpaPreparationZoneRepository;
    private final PreparationZoneDaoMapper preparationZoneDaoMapper;

    @Override
    public void save(PreparationZoneCatalog preparationZoneCatalog) {
        Set<PreparationZoneDao> preparationZoneDaos = preparationZoneCatalog.getPreparationZones().stream()
                .map(preparationZoneDaoMapper::toDao)
                .collect(Collectors.toSet());

        jpaPreparationZoneRepository.deleteAll();
        jpaPreparationZoneRepository.saveAll(preparationZoneDaos);
    }

    @Override
    public PreparationZoneCatalog get() {
        Set<PreparationZone> zones = jpaPreparationZoneRepository.findAll().stream()
                .map(preparationZoneDaoMapper::toDomain)
                .collect(Collectors.toSet());
        return PreparationZoneCatalog.with(zones);
    }
}
