package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class User {
    private Long id;
    private String customerNo;
    private String login;
    private String password;
    private String name;
    private UserRole role;
    private Boolean isActive;

    public boolean isAdmin() {
        return this.role == UserRole.ADMIN;
    }
    public boolean isEmployee() {
        return this.role == UserRole.EMPLOYEE;
    }
    public boolean isClient() {
        return this.role == UserRole.CLIENT;
    }
    public boolean isActive() {
        return this.isActive;
    }
}