package com.ordermanagement.withdrawal.infra.dao;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clients", schema = "withdrawal_db")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ClientDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id", unique = true)
    private Long clientId;

    @Column(name = "name", nullable = false)
    private String name;
}

