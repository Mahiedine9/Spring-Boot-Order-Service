package com.ordermanagement.withdrawal.domain.model;

import java.util.Map;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EmployeeStats {
    private Long employeeId;
    private Long totalDeliveries;
    private Map<Integer, Long> deliveriesByHour;
}