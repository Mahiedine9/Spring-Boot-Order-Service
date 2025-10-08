package com.ordermanagement.authService.service.impl;

import com.ordermanagement.authService.model.entity.Employee;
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

    //private final RoleRepository roleRepository;
    /**
     * JWTService used to generate tokens
     */
    private final JwtService jwtService;
    /**
     * BCryptPasswordEncoder used to encode passwords
     */
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public boolean authenticate(String username, String password) {
        Optional<Employee> employee = employeeRepository.findByEmployeeName(username);
        return employee.isPresent() && passwordEncoder.matches(password, employee.get().getPassword());
    }

    @Override
    public String login(String username, String password) {
        if (authenticate(username, password)) {
            Authentication authentication = new UsernamePasswordAuthenticationToken(username, null, List.of());
            Optional<Employee> employee = employeeRepository.findByEmployeeName(username);
            if (employee.isPresent()) {
                return jwtService.generateToken(authentication/*, employee.get().getRole()*/);
            }
        }
        return null;
    }
}
