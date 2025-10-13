package com.ordermanagement.authservice.controller;

import com.ordermanagement.authservice.model.form.LoginForm;
import com.ordermanagement.authservice.model.form.RegisterForm;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
public interface AuthController {

    /**
     * Login a user
     * @param loginForm the user to login
     * @return the response entity with the status of the login
     */
    @PostMapping("/login")
    ResponseEntity<?> loginEmployee(@RequestBody LoginForm loginForm);

    @PostMapping("/register")
    ResponseEntity<String> registerEmployee(@RequestBody RegisterForm registerForm);
}
