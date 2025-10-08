package com.ordermanagement.preparation.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class User {
    private final String username;
    private final Role role;

    public static User employeeFrom(String username) {
        return new User(username, Role.EMPLOYEE);
    }

    public static User adminFrom(String username) {
        return new User(username, Role.ADMIN);
    }
}

