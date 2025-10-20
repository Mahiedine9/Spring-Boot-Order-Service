package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.domain.model.Locker;

import java.util.Optional;

public interface LockerRepository {

    Optional<Locker> findById(String id);

    void save(Locker locker);
}
