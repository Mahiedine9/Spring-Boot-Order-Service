package com.ordermanagement.withdrawal.application;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.ordermanagement.withdrawal.domain.model.DailyStats;
import com.ordermanagement.withdrawal.domain.model.Delivery;
import com.ordermanagement.withdrawal.domain.model.EmployeeStats;
import com.ordermanagement.withdrawal.domain.model.Order;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeliveryStatisticsService {

    private final DeliveryService deliveryService;
    private final OrderService orderService;

    public DailyStats getDailyStats(LocalDate date) {
    LocalDateTime startOfDay = date.atStartOfDay();
    LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

    Set<Delivery> deliveries = deliveryService.listDeliveries().stream()
            .filter(d -> d.getDeliveredAt() != null)
            .filter(d -> !d.getDeliveredAt().isBefore(startOfDay))
            .filter(d -> !d.getDeliveredAt().isAfter(endOfDay))
            .collect(Collectors.toSet());

    Map<Integer, Long> deliveriesByHour = new HashMap<>();
    Double totalAmount = 0.0;

    for (Delivery delivery : deliveries) {
        int hour = delivery.getDeliveredAt().getHour();
        deliveriesByHour.merge(hour, 1L, Long::sum);

        Order order = orderService.getOrder(delivery.getOrderId());
        totalAmount += order.getTotalAmount();
    }

    return DailyStats.builder()
            .date(date)
            .totalDeliveries(deliveries.size())
            .totalRevenue(totalAmount)
            .deliveriesByHour(deliveriesByHour)
            .build();
    }
    
    public List<EmployeeStats> getEmployeeStats(LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        Set<Delivery> deliveries = deliveryService.listDeliveries().stream()
                .filter(d -> d.getDeliveredAt() != null)
                .filter(d -> !d.getDeliveredAt().isBefore(startOfDay))
                .filter(d -> !d.getDeliveredAt().isAfter(endOfDay))
                .collect(Collectors.toSet());

        Map<Long, Map<Integer, Long>> employeeHourlyStats = new HashMap<>();

        for (Delivery delivery : deliveries) {
            Long employeeId = delivery.getEmployeeId();
            int hour = delivery.getDeliveredAt().getHour();

            employeeHourlyStats
                    .computeIfAbsent(employeeId, k -> new HashMap<>())
                    .merge(hour, 1L, Long::sum);
        }

        return employeeHourlyStats.entrySet().stream()
                .map(entry -> EmployeeStats.builder()
                        .employeeId(entry.getKey())
                        .deliveriesByHour(entry.getValue())
                        .totalDeliveries(entry.getValue().values().stream()
                                .mapToLong(Long::longValue)
                                .sum())
                        .build())
                .collect(Collectors.toList());
    }
}