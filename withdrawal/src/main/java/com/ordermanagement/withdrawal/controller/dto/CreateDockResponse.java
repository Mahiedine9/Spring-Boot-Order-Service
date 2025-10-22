package com.ordermanagement.withdrawal.controller.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateDockResponse {
    private Integer dockNumber;
}
