package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.DeliveryDockCatalog;
import com.ordermanagement.withdrawal.domain.exception.DeliveryDockException;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.port.DeliveryDockRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class DeliveryDockService {

    private final DeliveryDockRepository dockRepository;

    public Set<DeliveryDock> listDocks() {
        return dockRepository.get().getDeliveryDocks();
    }

    public DeliveryDock getDock(Integer number) {
        return dockRepository.findByNumber(number)
                .orElseThrow(() -> DeliveryDockException.notFound(number));
    }

    private void validateAdmin(User user) {
        if (!user.getRole().isAdmin()) {
            throw DeliveryDockException.unauthorizedAccess();
        }
    }
    public void createDock(User user, DeliveryDock dock) {

        validateAdmin(user);

        if (dockRepository.findByNumber(dock.getNumber()).isPresent()) {
            throw DeliveryDockException.alreadyExists(dock.getNumber());
        }

        DeliveryDockCatalog current = dockRepository.get();

        Set<DeliveryDock> updated = new HashSet<>(current.getDeliveryDocks());

        updated.add(dock);

        dockRepository.save(DeliveryDockCatalog.with(updated));
    }

    public void updateDock(User user, DeliveryDock deliveryDock) {
        // TODO : take 2 docks into params?
        DeliveryDockCatalog current = dockRepository.get();

        if (current.getDeliveryDocks().stream()
                .noneMatch(dock -> Objects.equals(dock.getNumber(), deliveryDock.getNumber()))) {
            throw DeliveryDockException.notFound(deliveryDock.getNumber());
        }

        Set<DeliveryDock> updated = current.getDeliveryDocks().stream()
                .map(existing -> Objects.equals(existing.getNumber(), deliveryDock.getNumber()) ? deliveryDock : existing)
                .collect(Collectors.toSet());

        dockRepository.save(DeliveryDockCatalog.with(updated));
    }

    public void deleteDock(User user, int number) {
        DeliveryDockCatalog current = dockRepository.get();

        if (current.getDeliveryDocks().stream().noneMatch(deliveryDock -> deliveryDock.getNumber() == number)) {
            throw DeliveryDockException.notFound(number);
        }
        Set<DeliveryDock> updated = current.getDeliveryDocks().stream()
                .filter(deliveryDock -> deliveryDock.getNumber() != number)
                .collect(Collectors.toSet());

        dockRepository.save(DeliveryDockCatalog.with(updated));
    }
}
