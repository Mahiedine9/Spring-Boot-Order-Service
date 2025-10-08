package com.ordermanagement.preparation.controller.dto;

import com.ordermanagement.preparation.domain.model.Location;
import lombok.Builder;

@Builder
public record LocationDto(String shelf, String aisle) {
    public static LocationDto from(Location location) {

        return LocationDto.builder()
                .shelf(location.getShelf().value.toString())
                .aisle(location.getAisle().name())
                .build();
    }
}
