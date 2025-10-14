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
}