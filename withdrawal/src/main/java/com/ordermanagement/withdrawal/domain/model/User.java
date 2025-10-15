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

    public static User adminFrom(String admin) {
        return User.builder()
                .login(admin)
                .role(UserRole.ADMIN)
                .build();
    }

    public static User employeeFrom(String employee) {
        return User.builder()
                .login(employee)
                .role(UserRole.EMPLOYEE)
                .build();
    }
}