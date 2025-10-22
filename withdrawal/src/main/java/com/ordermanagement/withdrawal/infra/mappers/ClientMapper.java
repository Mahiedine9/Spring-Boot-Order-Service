package com.ordermanagement.withdrawal.infra.mappers;

import com.ordermanagement.withdrawal.domain.model.Client;
import com.ordermanagement.withdrawal.infra.dao.ClientDao;

public class ClientMapper {

    public static ClientDao toEntity(Client d) {
        if (d == null) return null;
        return ClientDao.builder()
                .clientId(d.getClientId())
                .name(d.getName())
                .build();
    }

    public static Client toDomain(ClientDao e) {
        if (e == null) return null;
        return Client.builder()
                .clientId(e.getClientId())
                .name(e.getName())
                .build();
    }
}

