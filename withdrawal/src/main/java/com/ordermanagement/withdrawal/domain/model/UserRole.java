package com.ordermanagement.withdrawal.domain.model;

import java.util.Objects;

public enum UserRole {
    CLIENT,
    EMPLOYEE,
    ADMIN;

    public boolean isAdmin() {
        return Objects.equals(ADMIN, this);
    }
}