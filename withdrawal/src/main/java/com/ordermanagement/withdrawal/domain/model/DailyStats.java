package com.ordermanagement.withdrawal.domain.model;

import java.time.LocalDate;
import java.util.Map;

import lombok.Builder;
import lombok.Getter;


@Getter
@Builder
public class DailyStats {
    private LocalDate date;
    private Integer totalDeliveries;
    private Double totalRevenue;
    private Map<Integer, Long> deliveriesByHour;
}