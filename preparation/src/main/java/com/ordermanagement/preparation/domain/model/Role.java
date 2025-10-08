package com.ordermanagement.preparation.domain.model;

import java.util.Objects;

public enum Role {
    ADMIN,
    EMPLOYEE;

    public boolean isAdmin() {
        return Objects.equals(ADMIN, this);
    }
}
