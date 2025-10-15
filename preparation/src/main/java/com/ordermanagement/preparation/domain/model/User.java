package com.ordermanagement.preparation.domain.model;

public record User(String username, Role role) {

    public static User employeeFrom(String username) {
        return new User(username, Role.EMPLOYEE);
    }

    public static User adminFrom(String username) {
        return new User(username, Role.ADMIN);
    }
}

