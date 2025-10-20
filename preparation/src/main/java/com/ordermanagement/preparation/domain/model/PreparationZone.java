package com.ordermanagement.preparation.domain.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
@EqualsAndHashCode
public class PreparationZone {
    private final String name;
    private final Integer number;
    private final Integer capacity;
    private StorageLevel storageLevel;
}
