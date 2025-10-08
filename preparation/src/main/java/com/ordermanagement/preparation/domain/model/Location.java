package com.ordermanagement.preparation.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
public class Location {
    private final Aisle aisle;
    private final Shelf shelf;

    public static final Location EMPTY = new Location(null, null);

    public static Location of(Aisle aisle, Shelf shelf) {
        return new Location(aisle, shelf);
    }

    public static Location from(String location) {
        String aisleLetter = location.substring(0, 1);
        int shelf = Integer.parseInt(location.substring(1));

        return Location.of(
                Aisle.valueOf(aisleLetter),
                Shelf.of(shelf)
        );
    }
}
