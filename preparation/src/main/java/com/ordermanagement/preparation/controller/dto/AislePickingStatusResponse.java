package com.ordermanagement.preparation.controller.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AislePickingStatusResponse {
    private final String aisle;
    private final boolean complete;
}
