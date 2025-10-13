package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import lombok.Builder;

@Builder
public record LocationDto(String shelf, String aisle) {
    public static LocationDto from(Location location) {

        return LocationDto.builder()
                .shelf(location.shelf().value.toString())
                .aisle(location.aisle().name())
                .build();
    }
}
