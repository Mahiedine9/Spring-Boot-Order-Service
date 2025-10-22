package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.EmployeeStats;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeStatsDTO {

    private Long employeeId;
    private Long totalDeliveries;
    private Map<Integer, Long> deliveriesByHour;

    public static EmployeeStatsDTO fromDomain(EmployeeStats stats) {
        return EmployeeStatsDTO.builder()
                .employeeId(stats.getEmployeeId())
                .totalDeliveries(stats.getTotalDeliveries())
                .deliveriesByHour(stats.getDeliveriesByHour())
                .build();
    }
}