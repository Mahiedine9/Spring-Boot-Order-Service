package com.ordermanagement.preparation.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ordermanagement.preparation.application.PreparationStatsService;
import com.ordermanagement.preparation.domain.model.EmployeeStats;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/statistics")
public class PreparationStatsResource {
    
    @NotNull
    private final PreparationStatsService preparationStatsService;


    @GetMapping("/preparation")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EmployeeStats>> getStats(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
            return ResponseEntity.ok(preparationStatsService.getEmployeeStats(startDate, endDate));
        }
}
