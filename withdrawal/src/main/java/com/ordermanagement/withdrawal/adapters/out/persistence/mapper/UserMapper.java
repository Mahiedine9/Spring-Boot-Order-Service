package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.UserEntity;
import com.ordermanagement.withdrawal.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(UserEntity entity) {
        return User.builder()
            .id(entity.getId())
            .customerNo(entity.getCustomerNo())
            .login(entity.getLogin())
            .password(entity.getPassword())
            .name(entity.getName())
            .role(entity.getRole())
            .isActive(entity.getIsActive())
            .build();
    }

    public UserEntity toEntity(User domain) {
        return UserEntity.builder()
            .id(domain.getId())
            .customerNo(domain.getCustomerNo())
            .login(domain.getLogin())
            .password(domain.getPassword())
            .name(domain.getName())
            .role(domain.getRole())
            .isActive(domain.getIsActive())
            .build();
    }

    public void updateEntity(User domain, UserEntity entity) {
        entity.setCustomerNo(domain.getCustomerNo());
        entity.setLogin(domain.getLogin());
        entity.setPassword(domain.getPassword());
        entity.setName(domain.getName());
        entity.setRole(domain.getRole());
        entity.setIsActive(domain.getIsActive());
    }
}