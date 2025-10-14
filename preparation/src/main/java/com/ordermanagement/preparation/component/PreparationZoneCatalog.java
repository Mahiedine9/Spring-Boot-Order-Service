package com.ordermanagement.preparation.component;

import com.ordermanagement.preparation.domain.model.PreparationZone;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.Collections;
import java.util.Set;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class PreparationZoneCatalog {
    private final Set<PreparationZone> preparationZones;
    public static final PreparationZoneCatalog EMPTY = PreparationZoneCatalog.with(Collections.emptySet());
}
