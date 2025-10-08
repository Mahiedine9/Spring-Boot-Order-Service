package com.ordermanagement.authService.service;

import com.ordermanagement.authService.model.form.LoginForm;
import com.ordermanagement.authService.model.form.RegisterForm;

public interface AuthService {

    /**
     * Authenticate a user with a username and a password
     * @param username the username of the user
     * @param password the password of the user
     * @return true if the user is authenticated, false otherwise
     */
    boolean authenticate(String username, String password);

    /**
     * Login a user with a username and a password
     * @param loginForm the login form
     * @return a token represented as a string if the user is authenticated, null otherwise
     */
    String login(LoginForm loginForm);

    String register(RegisterForm registerForm);
}
