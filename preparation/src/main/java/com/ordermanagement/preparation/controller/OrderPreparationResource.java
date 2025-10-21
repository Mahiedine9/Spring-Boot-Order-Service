package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.*;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderPreparationResource {

    @NonNull
    private final OrderPreparationService orderPreparationService;

    // US: "fournir la liste des commandes à préparer" (on renvoie minimal: les numéros)
    @GetMapping("/to-prepare")
    public List<Integer> getOrdersToPrepare() {
        return orderPreparationService.getOrdersToPrepare().stream()
                .map(order -> order.getOrderId().getValue())
                .toList();
    }

    // US: "commencer la préparation : casier + niveau => liste des produits (ref, libellé, qté)"
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{orderNumber}/start/{lockerNumber}/level/{storageLevel}")
    public GetProductsResponse startPreparation(@PathVariable Integer orderNumber,
                                                @PathVariable Integer lockerNumber,
                                                @PathVariable String storageLevel) {
        List<ProductDto> products = orderPreparationService.startPreparation(
                        OrderNumber.from(orderNumber),
                        LockerNumber.from(lockerNumber),
                        StorageLevel.from(storageLevel))
                .stream().map(ProductDto::from).toList();
        return GetProductsResponse.builder().products(products).build();
    }

    // US: "ajouter les produits au fur et à mesure" (associer produit ↔ casier)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{orderNumber}/locker/{lockerNumber}/product/{productCode}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addProductToLocker(@PathVariable Integer orderNumber,
                                   @PathVariable Integer lockerNumber,
                                   @PathVariable String productCode) {
        orderPreparationService.addProductToLocker(
                OrderNumber.from(orderNumber),
                LockerNumber.from(lockerNumber),
                ProductCode.from(productCode)
        );
    }

    // US: "casier plein → changer de casier et reprendre l’étape 2"
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{orderNumber}/locker/{lockerNumber}/change")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeLocker(@PathVariable Integer orderNumber,
                             @PathVariable Integer lockerNumber) {
        orderPreparationService.changeLocker(OrderNumber.from(orderNumber), LockerNumber.from(lockerNumber));
    }

    // US: "terminer le casier courant" (tout cocher → renvoyer les produits restants à ranger)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/lockers/{lockerNumber}/finish")
    public GetProductsResponse finishLocker(@PathVariable Integer lockerNumber) {
        List<ProductDto> remaining = orderPreparationService.finishLocker(LockerNumber.from(lockerNumber))
                .stream().map(ProductDto::from).toList();
        return GetProductsResponse.builder().products(remaining).build();
    }

    // US: "produits restants pour un niveau"
    @GetMapping("/{orderNumber}/remaining/{storageLevel}")
    public GetProductsResponse getRemaining(@PathVariable Integer orderNumber,
                                            @PathVariable String storageLevel) {
        List<ProductDto> products = orderPreparationService.getRemainingProducts(
                        OrderNumber.from(orderNumber),
                        StorageLevel.from(storageLevel))
                .stream().map(ProductDto::from).toList();
        return GetProductsResponse.builder().products(products).build();
    }

    // US: "passer au niveau suivant jusqu’à tout traiter"
    @GetMapping("/{orderNumber}/next-level")
    public String nextLevel(@PathVariable Integer orderNumber) {
        return orderPreparationService.getNextStorageLevel(OrderNumber.from(orderNumber)).name();
    }

    // US: "une fois tout rangé, commande → prête à livrer"
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{orderNumber}/finalize")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void finalizeOrder(@PathVariable Integer orderNumber) {
        orderPreparationService.finalizeOrderIfComplete(OrderNumber.from(orderNumber));
    }
}