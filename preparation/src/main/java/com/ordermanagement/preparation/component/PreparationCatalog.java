package com.ordermanagement.preparation.component;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Collections;
import java.util.Set;

import com.ordermanagement.preparation.domain.model.Preparation;

@Getter
@Setter
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class PreparationCatalog {

    private final Set<Preparation> preparations;

    public static final PreparationCatalog EMPTY = PreparationCatalog.with(Collections.emptySet());
}