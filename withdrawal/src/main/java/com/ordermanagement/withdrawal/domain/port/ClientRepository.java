package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.domain.model.Client;

import java.util.Optional;

public interface ClientRepository {

    Optional<Client> findById(Long id);
}

