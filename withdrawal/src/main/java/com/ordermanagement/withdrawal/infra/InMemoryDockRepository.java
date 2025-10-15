package com.ordermanagement.withdrawal.infra;

import com.ordermanagement.withdrawal.domain.model.Dock;
import com.ordermanagement.withdrawal.domain.model.DockId;
import com.ordermanagement.withdrawal.domain.port.DockRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryDockRepository implements DockRepository {
    private final Map<Integer, Dock> db = new ConcurrentHashMap<>();

    @Override public Set<Dock> findAll(){ return db.values().stream().collect(Collectors.toSet()); }
    @Override public Optional<Dock> findById(DockId id){ return Optional.ofNullable(db.get(id.getValue())); }
    @Override public void upsert(Dock dock){ db.put(dock.getId().getValue(), dock); }
    @Override public void delete(DockId id){ db.remove(id.getValue()); }
    @Override public boolean exists(DockId id){ return db.containsKey(id.getValue()); }
}