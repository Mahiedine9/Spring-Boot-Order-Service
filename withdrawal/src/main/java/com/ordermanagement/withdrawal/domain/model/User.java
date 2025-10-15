package com.ordermanagement.withdrawal.domain.model;

import lombok.Value;

@Value(staticConstructor = "of")
public class User {
    String login;
    Role role;
    public boolean isAdmin(){ return role == Role.ADMIN; }
}
