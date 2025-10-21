package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class NextStorageLevelResponse {
    private final Integer orderNumber;
    private final StorageLevel nextStorageLevel;
}