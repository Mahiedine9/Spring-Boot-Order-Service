package com.ordermanagement.authService.repository;

import com.ordermanagement.authService.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmployeeName(String employeeName);

    Optional<Employee> findByLogin(String login);
}
