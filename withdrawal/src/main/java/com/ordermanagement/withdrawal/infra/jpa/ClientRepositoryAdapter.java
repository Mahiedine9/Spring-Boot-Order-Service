package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.domain.model.Client;
import com.ordermanagement.withdrawal.domain.port.ClientRepository;
import com.ordermanagement.withdrawal.infra.mappers.ClientMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements ClientRepository {

    private final ClientJpaRepository jpa;

    @Override
    public Optional<Client> findById(Long id) {
        return jpa.findById(id).map(ClientMapper::toDomain);
    }
}

