package com.ordermanagement.preparation.infra.jpa;

import java.util.Set;
import java.util.stream.Collectors;

import com.ordermanagement.preparation.component.PreparationCatalog;
import com.ordermanagement.preparation.domain.model.Preparation;
import com.ordermanagement.preparation.domain.port.PreparationRepository;
import com.ordermanagement.preparation.infra.dao.PreparationDao;
import com.ordermanagement.preparation.infra.mappers.PreparationDaoMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JpaPreparationRepositoryAdapter implements PreparationRepository {

    private final JpaPreparationRepository jpaPreparationRepository;
    private final PreparationDaoMapper preparationDaoMapper;

    @Override
    public PreparationCatalog get() {
        Set<Preparation> preparations = jpaPreparationRepository.findAll().stream()
                .map(preparationDaoMapper::toDomain)
                .collect(Collectors.toSet());
        return PreparationCatalog.with(preparations);
    }

    @Override
    public void save(PreparationCatalog catalog) {
        Set<PreparationDao> preparationDaos = catalog.getPreparations().stream()
                .map(preparationDaoMapper::toDao)
                .collect(Collectors.toSet());

        jpaPreparationRepository.saveAll(preparationDaos);
    }

}