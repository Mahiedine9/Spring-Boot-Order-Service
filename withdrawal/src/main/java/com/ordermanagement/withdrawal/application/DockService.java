package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.domain.exception.DockException;
import com.ordermanagement.withdrawal.domain.model.*;
import com.ordermanagement.withdrawal.domain.port.DockRepository;
import com.ordermanagement.withdrawal.infra.InMemoryUserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Set;

@RequiredArgsConstructor
public class DockService {

    private final DockRepository docks;
    private final InMemoryUserRepository users;

    public Set<Dock> list(String login){
        ensureAdmin(login);
        return docks.findAll();
    }

    public Dock create(String login, int number, int x, int y, int length, int width){
        ensureAdmin(login);
        DockId id = DockId.of(number);
        if (docks.exists(id)) throw new DockException("Le quai " + number + " existe déjà");
        var dock = Dock.builder()
                .id(id).coordinates(Coordinates.of(x,y)).size(Size.of(length,width)).build();
        docks.upsert(dock);
        return dock;
    }

    public Dock update(String login, int number, int x, int y, int length, int width){
        ensureAdmin(login);
        DockId id = DockId.of(number);
        if (!docks.exists(id)) throw new DockException("Le quai " + number + " n'existe pas");
        var dock = Dock.builder()
                .id(id).coordinates(Coordinates.of(x,y)).size(Size.of(length,width)).build();
        docks.upsert(dock);
        return dock;
    }

    public void delete(String login, int number){
        ensureAdmin(login);
        docks.delete(DockId.of(number));
    }

    private void ensureAdmin(String login){
        var user = users.findByLogin(login).orElseThrow(() -> new DockException("Utilisateur inconnu"));
        if (!user.isAdmin()) throw new DockException("Opération réservée aux administrateurs");
    }
}
