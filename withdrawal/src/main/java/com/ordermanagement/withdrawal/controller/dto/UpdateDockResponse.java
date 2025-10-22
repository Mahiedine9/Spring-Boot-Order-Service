package com.ordermanagement.withdrawal.controller.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateDockResponse {
    private Integer dockNumber;
    private String coordinate;
    private String size;
    private Boolean available;
}
