package com.ordermanagement.preparation.domain.model;

public record Location(Aisle aisle, Shelf shelf) {

    public static final Location UNASSIGNED = new Location(null, null);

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
