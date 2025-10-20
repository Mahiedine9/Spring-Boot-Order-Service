package com.ordermanagement.authservice.service;

import com.ordermanagement.authservice.model.form.LoginForm;
import com.ordermanagement.authservice.model.form.RegisterForm;

public interface AuthService {

    boolean authenticate(String login, String password);

    String login(LoginForm loginForm);

    String register(RegisterForm registerForm);
}
