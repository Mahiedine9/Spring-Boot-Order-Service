package com.ordermanagement.withdrawal.domain.port;

import com.ordermanagement.withdrawal.domain.model.Dock;
import com.ordermanagement.withdrawal.domain.model.DockId;

import java.util.Optional;
import java.util.Set;

public interface DockRepository {
    Set<Dock> findAll();
    Optional<Dock> findById(DockId id);
    void upsert(Dock dock);
    void delete(DockId id);
    boolean exists(DockId id);
}
