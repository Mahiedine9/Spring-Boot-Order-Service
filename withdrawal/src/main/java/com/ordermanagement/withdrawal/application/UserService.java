package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.UserCatalog;
import com.ordermanagement.withdrawal.domain.exception.UserException;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.port.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Set<User> listUsers() {
        return userRepository.get().getUsers();
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> UserException.notFound(id));
    }

    public User getUserByLogin(String login) {
        return userRepository.findByLogin(login)
                .orElseThrow(() -> UserException.notFoundByLogin(login));
    }

    public User getUserByCustomerNo(String customerNo) {
        return userRepository.findByCustomerNo(customerNo)
                .orElseThrow(() -> UserException.notFoundByCustomerNo(customerNo));
    }

    public void createUser(User user) {
        if (userRepository.findByLogin(user.getLogin()).isPresent()) {
            throw UserException.alreadyExists(user.getLogin());
        }

        UserCatalog current = userRepository.get();
        Set<User> updated = new HashSet<>(current.getUsers());
        updated.add(user);

        userRepository.save(UserCatalog.with(updated));
    }

    public void updateUser(User user) {
        UserCatalog current = userRepository.get();

        if (current.getUsers().stream()
                .noneMatch(u -> Objects.equals(u.getId(), user.getId()))) {
            throw UserException.notFound(user.getId());
        }

        Set<User> updated = current.getUsers().stream()
                .map(existing -> Objects.equals(existing.getId(), user.getId()) ? user : existing)
                .collect(Collectors.toSet());

        userRepository.save(UserCatalog.with(updated));
    }

    public void deleteUser(Long id) {
        UserCatalog current = userRepository.get();

        if (current.getUsers().stream().noneMatch(user -> user.getId().equals(id))) {
            throw UserException.notFound(id);
        }

        Set<User> updated = current.getUsers().stream()
                .filter(user -> !user.getId().equals(id))
                .collect(Collectors.toSet());

        userRepository.save(UserCatalog.with(updated));
    }
}