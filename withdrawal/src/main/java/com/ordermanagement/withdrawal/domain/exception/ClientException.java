package com.ordermanagement.withdrawal.domain.exception;

public class ClientException extends RuntimeException {

    private ClientException(String message) {
        super(message);
    }

    public static ClientException notFound(Long clientId) {
        return new ClientException("Client not found with id: " + clientId);
    }
}

