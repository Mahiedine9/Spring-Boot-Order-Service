package com.ordermanagement.withdrawal.controller.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class GetOrdersResponse {
    private List<OrderDto> orders;
}
