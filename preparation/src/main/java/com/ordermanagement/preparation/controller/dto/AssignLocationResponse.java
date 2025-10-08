package com.ordermanagement.preparation.controller.dto;

import lombok.Builder;

@Builder
public record AssignLocationResponse(String productCode, LocationDto location) {
}
