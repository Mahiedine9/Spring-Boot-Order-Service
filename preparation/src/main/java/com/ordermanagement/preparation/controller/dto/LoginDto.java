package com.ordermanagement.preparation.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {
    @NonNull
    private String login;
    @NonNull
    private String password;
}
