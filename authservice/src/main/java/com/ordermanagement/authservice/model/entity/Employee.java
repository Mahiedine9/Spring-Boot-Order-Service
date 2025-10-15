package com.ordermanagement.authservice.model.entity;

import com.ordermanagement.authservice.model.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String employeeName;

    private String login;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean active;
}
