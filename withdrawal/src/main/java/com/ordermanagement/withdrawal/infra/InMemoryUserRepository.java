package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.domain.model.Role;
import com.ordermanagement.withdrawal.domain.model.User;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();
    public InMemoryUserRepository(){
        users.put("admin1", User.of("admin1", Role.ADMIN));
        users.put("user1", User.of("user1", Role.USER));
    }
    public Optional<User> findByLogin(String login){ return Optional.ofNullable(users.get(login)); }
}
