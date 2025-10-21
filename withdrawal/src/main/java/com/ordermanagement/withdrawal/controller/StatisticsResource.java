package com.ordermanagement.withdrawal.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ordermanagement.withdrawal.application.DeliveryStatisticsService;
import com.ordermanagement.withdrawal.controller.dto.DailyStatsDTO;
import com.ordermanagement.withdrawal.controller.dto.EmployeeStatsDTO;
import com.ordermanagement.withdrawal.domain.model.DailyStats;
import com.ordermanagement.withdrawal.domain.model.EmployeeStats;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("statistics")
public class StatisticsResource {

    private final DeliveryStatisticsService statisticsService;

    @GetMapping("/daily")
    public ResponseEntity<DailyStatsDTO> getDailyStats(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        
        DailyStats stats = statisticsService.getDailyStats(date);
        
        return ResponseEntity.ok(DailyStatsDTO.fromDomain(stats));
    }

    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeStatsDTO>> getEmployeeStats(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        
        List<EmployeeStats> stats = statisticsService.getEmployeeStats(date);
        
        List<EmployeeStatsDTO> dtos = stats.stream()
                .map(EmployeeStatsDTO::fromDomain)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(dtos);
    }
}