package com.ordermanagement.preparation.application;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ordermanagement.preparation.domain.model.EmployeeStats;
import com.ordermanagement.preparation.domain.model.Preparation;
import com.ordermanagement.preparation.domain.port.PreparationRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PreparationStatsService {

    private final PreparationRepository preparationRepository;

    public List<EmployeeStats> getEmployeeStats(LocalDateTime startDate, LocalDateTime endDate) {

        Set<Preparation> preparations = preparationRepository.get().getPreparations().stream()
            .filter(p -> !(p.getPrepareAt()).isBefore(startDate))
            .filter(p -> !(p.getPrepareAt()).isAfter(endDate))
            .collect(Collectors.toSet());

        List<EmployeeStats> employeeStats = preparations.stream()
            .collect(Collectors.groupingBy(
                Preparation::getEmployeeId,
                Collectors.counting()
            ))
            .entrySet().stream()
            .map(entry -> EmployeeStats.builder().employeeId(entry.getKey()).totalPreparations(entry.getValue()).build())
            .collect(Collectors.toList());

        return employeeStats;
    }
    
}
