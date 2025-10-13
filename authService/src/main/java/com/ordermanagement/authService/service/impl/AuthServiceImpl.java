package com.ordermanagement.authService.service.impl;

import com.ordermanagement.authService.model.entity.Employee;
import com.ordermanagement.authService.model.enums.Role;
import com.ordermanagement.authService.model.form.LoginForm;
import com.ordermanagement.authService.model.form.RegisterForm;
import com.ordermanagement.authService.repository.EmployeeRepository;
import com.ordermanagement.authService.service.AuthService;
import com.ordermanagement.authService.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    /**
     * UserAccountRepository used to manage the user accounts with JPA
     */
    private final EmployeeRepository employeeRepository;

    /**
     * JWTService used to generate tokens
     */
    private final JwtService jwtService;
    /**
     * BCryptPasswordEncoder used to encode passwords
     */
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public boolean authenticate(String login, String password) {
        Optional<Employee> employee = employeeRepository.findByLogin(login);
        return employee.isPresent() && passwordEncoder.matches(password, employee.get().getPassword());
    }

    @Override
    public String login(LoginForm loginForm) {
        if (authenticate(loginForm.getLogin(), loginForm.getPassword())) {
            Authentication authentication = new UsernamePasswordAuthenticationToken(loginForm.getLogin(), null, List.of());
            Optional<Employee> employee = employeeRepository.findByLogin(loginForm.getLogin());
            if (employee.isPresent()) {
                return jwtService.generateToken(authentication, employee.get().getRole());
            }
        }
        return null;
    }

    @Override
    public String register(RegisterForm registerForm) {
        Employee employee = new Employee(
            null, 
            registerForm.getEmployeeName(), 
            registerForm.getLogin(),
            passwordEncoder.encode(registerForm.getPassword()), 
            Role.EMPLOYEE, 
            true);
        try {
            employeeRepository.save(employee);
            return "Employee register !";
        } catch (Exception e) {
            throw new RuntimeException("Employee register failed");
        }
    }
}
