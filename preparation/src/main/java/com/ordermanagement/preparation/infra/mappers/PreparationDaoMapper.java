package com.ordermanagement.preparation.infra.mappers;

import com.ordermanagement.preparation.domain.model.Preparation;
import com.ordermanagement.preparation.infra.dao.PreparationDao;

public class PreparationDaoMapper {
    public PreparationDao toDao(Preparation preparation) {
        if (preparation == null) return null;

        return PreparationDao.builder()
                .id(preparation.getId())
                .orderId(preparation.getOrderId())
                .employeeId(preparation.getEmployeeId())
                .prepareAt(preparation.getPrepareAt())
                .build();
    }

    public Preparation toDomain(PreparationDao dao) {
        if (dao == null) return null;

        return Preparation.builder()
                .id(dao.getId())
                .orderId(dao.getOrderId())
                .employeeId(dao.getEmployeeId())
                .prepareAt(dao.getPrepareAt())
                .build();
    }
}
