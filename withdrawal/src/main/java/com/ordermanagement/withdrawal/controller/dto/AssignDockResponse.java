package com.ordermanagement.withdrawal.controller.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AssignDockResponse {
    private Long orderId;
    private Integer dockNumber;
}
