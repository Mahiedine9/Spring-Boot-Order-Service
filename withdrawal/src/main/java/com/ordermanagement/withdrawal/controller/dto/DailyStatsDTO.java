package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.DailyStats;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyStatsDTO {

    private LocalDate date;
    private Integer totalDeliveries;
    private Double totalRevenue;
    private Map<Integer, Long> deliveriesByHour;

    public static DailyStatsDTO fromDomain(DailyStats stats) {
        return DailyStatsDTO.builder()
                .date(stats.getDate())
                .totalDeliveries(stats.getTotalDeliveries())
                .totalRevenue(stats.getTotalRevenue())
                .deliveriesByHour(stats.getDeliveriesByHour())
                .build();
    }
}