package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.component.UserCatalog;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.port.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class InMemoryUserRepository implements UserRepository {

    private UserCatalog userCatalog = UserCatalog.EMPTY;

    @Override
    public Optional<User> findById(Long id) {
        return userCatalog.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<User> findByCustomerNo(String customerNo) {
        return userCatalog.getUsers().stream()
                .filter(user -> customerNo.equals(user.getCustomerNo()))
                .findFirst();
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return userCatalog.getUsers().stream()
                .filter(user -> login.equals(user.getLogin()))
                .findFirst();
    }

    @Override
    public UserCatalog get() {
        return userCatalog;
    }

    @Override
    public void save(UserCatalog catalog) {
        userCatalog = catalog;
    }
}