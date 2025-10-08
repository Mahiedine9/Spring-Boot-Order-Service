package com.ordermanagement.authService.controller.impl;

import com.ordermanagement.authService.controller.AuthController;
import com.ordermanagement.authService.model.entity.Employee;
import com.ordermanagement.authService.model.form.LoginForm;
import com.ordermanagement.authService.model.form.RegisterForm;
import com.ordermanagement.authService.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthControllerImpl.class);

    private final AuthService authService;

    @Override
    public ResponseEntity<?> loginEmployee(@RequestBody LoginForm loginForm) {
        log.info("Logging in user with username: {}", loginForm.getUsername());
        String token = authService.login(loginForm);
        if (token != null) {
            log.info("User logged in successfully");
            return ResponseEntity.ok(token);
        } else {
            log.warn("Invalid credentials");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Exception("Invalid credentials"));
        }
    }

    @Override
    public ResponseEntity<String> registerEmployee(RegisterForm registerForm) {
        return  ResponseEntity.status(HttpStatus.CREATED).body(authService.register(registerForm));
    }
}
