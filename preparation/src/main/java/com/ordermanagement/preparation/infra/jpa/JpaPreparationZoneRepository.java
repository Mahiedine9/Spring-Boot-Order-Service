package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.infra.dao.PreparationZoneDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPreparationZoneRepository extends JpaRepository<PreparationZoneDao, Long> {
}
