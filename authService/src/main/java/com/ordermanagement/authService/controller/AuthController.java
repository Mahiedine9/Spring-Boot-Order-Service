package com.ordermanagement.authService.controller;

import com.ordermanagement.authService.model.form.LoginForm;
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
     * @param login the user to login
     * @return the response entity with the status of the login
     */
    @PostMapping("/login")
    ResponseEntity<?> loginUser(@RequestBody LoginForm login);
}
