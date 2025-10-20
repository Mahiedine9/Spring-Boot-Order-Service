package com.ordermanagement.preparation.application;

import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Locker;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderStatus;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.Shelf;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.LockerRepository;
import com.ordermanagement.preparation.domain.port.CommandRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class PreparationService {

    private final CommandRepository commandRepository;
    private final LockerRepository lockerRepository;
    private final ProductService productService;

    public List<Order> listCommandsToPrepare() {
        return commandRepository.findCommandsToDeliverWithinNextMinutes(60)
                .stream()
                .filter(cmd -> cmd.getStatus() == OrderStatus.IN_PROCESS)
                .collect(Collectors.toList());
    }

    public Order selectCommand(String commandId) {
        return commandRepository.findById(commandId)
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée : " + commandId));
    }

    public List<Product> getProductsByStorageLevel(Order command, StorageLevel level) {
        return command.getProducts().stream()
                .filter(p -> p.getStorageLevel() == level)
                .filter(p -> !p.isPicked())
                .collect(Collectors.toList());
    }

    public void assignProductToCasier(String commandId, String productCodeValue, String casierId) {
        Order command = selectCommand(commandId);
        Product product = command.getProducts().stream()
                .filter(p -> p.getProductCode().getValue().equals(productCodeValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé dans la commande : " + productCodeValue));

        Locker casier = lockerRepository.findById(casierId)
                .orElseThrow(() -> new IllegalArgumentException("Casier non trouvé : " + casierId));

        if (casier.getCurrentLoad() >= casier.getCapacity()) {
            throw new IllegalStateException("Casier plein : " + casierId);
        }

        productService.assignLocationToProduct(
                product.getProductCode(),
                Location.of(
                        Aisle.valueOf(casierId),
                        Shelf.of(casier.getCurrentLoad() + 1)
                )
        );

        product.setPicked(true);
        casier.setCurrentLoad(casier.getCurrentLoad() + 1);

        lockerRepository.save(casier);
        commandRepository.save(command);
    }

    public boolean isStorageLevelComplete(Order command, StorageLevel level) {
        return command.getProducts().stream()
                .filter(p -> p.getStorageLevel() == level)
                .allMatch(Product::isPicked);
    }

    public void finalizeCommandIfComplete(Order command) {
        boolean allPicked = command.getProducts().stream().allMatch(Product::isPicked);
        if (allPicked) {
            command.setStatus(OrderStatus.READY_TO_DELIVER);
            commandRepository.save(command);
        }
    }
}

