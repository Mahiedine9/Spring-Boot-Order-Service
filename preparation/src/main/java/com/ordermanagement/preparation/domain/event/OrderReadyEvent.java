package com.ordermanagement.preparation.domain.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderReadyEvent {
    private Integer orderNumber;
    private LocalDateTime readyAt;
}

