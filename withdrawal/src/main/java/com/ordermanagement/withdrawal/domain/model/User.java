package com.ordermanagement.withdrawal.domain.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    private Long id;
    private String customerNo;
    private String login;
    private String password;
    private String name;
    private UserRole role;
    
    @Builder.Default
    private Boolean active = true;

    public boolean isActive() {
        return active != null && active;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public boolean isClient() {
        return role == UserRole.CLIENT;
    }

    public boolean isEmployee() {
        return role == UserRole.EMPLOYEE;
    }

    public boolean isAdmin() {
        return role == UserRole.ADMIN;
    }

    public boolean hasRole(UserRole requiredRole) {
        return this.role == requiredRole;
    }
}