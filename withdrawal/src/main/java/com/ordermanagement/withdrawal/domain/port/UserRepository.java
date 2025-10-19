package com.ordermanagement.withdrawal.domain.port;

import java.util.Optional;

import com.ordermanagement.withdrawal.component.UserCatalog;
import com.ordermanagement.withdrawal.domain.model.User;

public interface UserRepository {

    Optional<User> findById(Long id);

    Optional<User> findByCustomerNo(String customerNo);

    Optional<User> findByLogin(String login);

    UserCatalog get();

    void save(UserCatalog catalog);
}