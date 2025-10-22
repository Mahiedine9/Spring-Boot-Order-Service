package com.ordermanagement.preparation.domain.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EmployeeStats {
    private Long employeeId;
    private Long totalPreparations;
}