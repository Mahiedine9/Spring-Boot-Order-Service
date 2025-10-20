package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.Builder;

@Builder
public record AssignStorageLevelResponse(String productCode, StorageLevel storageLevel) {
}
