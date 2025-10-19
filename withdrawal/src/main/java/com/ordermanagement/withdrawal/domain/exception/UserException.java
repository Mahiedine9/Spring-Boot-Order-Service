package com.ordermanagement.withdrawal.domain.exception;

public class UserException extends RuntimeException {

    private UserException(String message) {
        super(message);
    }

    public static UserException notFound(Long id) {
        return new UserException("User " + id + " not found");
    }

    public static UserException notFoundByLogin(String login) {
        return new UserException("User not found with login: " + login);
    }

    public static UserException notFoundByCustomerNo(String customerNo) {
        return new UserException("Customer not found: " + customerNo);
    }

    public static UserException alreadyExists(String login) {
        return new UserException("User with login " + login + " already exists");
    }

    public static UserException notActive(String login) {
        return new UserException("User account is not active: " + login);
    }

    public static UserException notAClient(String login) {
        return new UserException("User is not a client: " + login);
    }

    public static UserException notAnEmployee(String login) {
        return new UserException("User is not an employee: " + login);
    }

    public static UserException notAnAdmin(String login) {
        return new UserException("User is not an admin: " + login);
    }
}