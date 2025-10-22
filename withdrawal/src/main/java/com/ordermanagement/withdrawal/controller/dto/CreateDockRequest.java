package com.ordermanagement.withdrawal.controller.dto;

import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDockRequest {
    private Integer number;
    private Coordinate coordinate;
    private Size size;
}