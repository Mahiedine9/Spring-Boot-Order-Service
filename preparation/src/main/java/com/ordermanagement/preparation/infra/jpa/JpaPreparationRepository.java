package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.infra.dao.PreparationDao;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPreparationRepository extends JpaRepository<PreparationDao, Long> {
}