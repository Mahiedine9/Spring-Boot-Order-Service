package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Value;

@Value @Builder
public class Dock {
    DockId id;
    Coordinates coordinates;
    Size size;
}