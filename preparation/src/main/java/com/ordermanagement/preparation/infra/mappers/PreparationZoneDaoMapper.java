package com.ordermanagement.preparation.infra.mappers;

import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.infra.dao.PreparationZoneDao;

public class PreparationZoneDaoMapper {

    public PreparationZoneDao toDao(PreparationZone zone) {
        if (zone == null) return null;

        return PreparationZoneDao.builder()
                .name(zone.getName())
                .number(zone.getNumber())
                .capacity(zone.getCapacity())
                .storageLevel(zone.getStorageLevel() != null ? zone.getStorageLevel().name() : null)
                .build();
    }

    public PreparationZone toDomain(PreparationZoneDao dao) {
        if (dao == null) return null;

        return PreparationZone.builder()
                .name(dao.getName())
                .number(dao.getNumber())
                .capacity(dao.getCapacity())
                .storageLevel(dao.getStorageLevel() != null ? StorageLevel.valueOf(dao.getStorageLevel()) : null)
                .build();
    }
}