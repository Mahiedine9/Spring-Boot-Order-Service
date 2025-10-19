package com.ordermanagement.withdrawal.component;

import com.ordermanagement.withdrawal.domain.model.User;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.Set;


@Data
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class UserCatalog {
    private final Set<User> users;
    public static final UserCatalog EMPTY = UserCatalog.with(Collections.emptySet());
}