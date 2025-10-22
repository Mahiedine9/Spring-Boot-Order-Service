package com.ordermanagement.preparation.controller;

import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.controller.dto.GetProductsResponse;
import com.ordermanagement.preparation.controller.dto.NextStorageLevelResponse;
import com.ordermanagement.preparation.controller.dto.OrderNumbersResponse;
import com.ordermanagement.preparation.controller.dto.ProductDto;
import com.ordermanagement.preparation.domain.model.LockerNumber;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderPreparationResource {

    @NonNull
    private final OrderPreparationService orderPreparationService;

    private final JwtDecoder jwtDecoder;

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/to-prepare")
    public OrderNumbersResponse getOrdersToPrepare() {
        List<Integer> orderNumbers = orderPreparationService.getOrdersToPrepare()
                .stream()
                .map(order -> order.getOrderNumber().getValue())
                .toList();

        return OrderNumbersResponse.builder()
                .orderNumbers(orderNumbers)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/{orderNumber}/start/{lockerNumber}/level/{storageLevel}")
    public GetProductsResponse startPreparation(@PathVariable Integer orderNumber,
                                                @PathVariable Integer lockerNumber,
                                                @PathVariable String storageLevel) {

        List<ProductDto> products = orderPreparationService.startPreparation(
                        OrderNumber.from(orderNumber),
                        LockerNumber.from(lockerNumber),
                        StorageLevel.from(storageLevel))
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/{orderNumber}/locker/{lockerNumber}/product/{productCode}")
    public void addProductToLocker(@PathVariable Integer orderNumber,
                                   @PathVariable Integer lockerNumber,
                                   @PathVariable String productCode) {

        orderPreparationService.addProductToLocker(
                OrderNumber.from(orderNumber),
                LockerNumber.from(lockerNumber),
                ProductCode.from(productCode)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/{orderNumber}/locker/{lockerNumber}/change")
    public void changeLocker(@PathVariable Integer orderNumber,
                             @PathVariable Integer lockerNumber) {

        orderPreparationService.changeLocker(
                OrderNumber.from(orderNumber),
                LockerNumber.from(lockerNumber)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/lockers/{lockerNumber}/finish")
    public GetProductsResponse finishLocker(@PathVariable Integer lockerNumber) {

        List<ProductDto> remaining = orderPreparationService.finishLocker(
                        LockerNumber.from(lockerNumber))
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(remaining)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/{orderNumber}/remaining/{storageLevel}")
    public GetProductsResponse getRemainingProducts(@PathVariable Integer orderNumber,
                                                    @PathVariable String storageLevel) {

        List<ProductDto> products = orderPreparationService.getRemainingProducts(
                        OrderNumber.from(orderNumber),
                        StorageLevel.from(storageLevel))
                .stream()
                .map(ProductDto::from)
                .toList();

        return GetProductsResponse.builder()
                .products(products)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @GetMapping("/{orderNumber}/next-level")
    public NextStorageLevelResponse getNextStorageLevel(@PathVariable Integer orderNumber) {
        StorageLevel nextLevel = orderPreparationService.getNextStorageLevel(
                OrderNumber.from(orderNumber));

        return NextStorageLevelResponse.builder()
                .orderNumber(orderNumber)
                .nextStorageLevel(nextLevel)
                .build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
    @PostMapping("/{orderNumber}/finalize")
    public void finalizeOrderIfComplete(@RequestHeader("Authorization") String authorizationHeader, @PathVariable Integer orderNumber) {

        Long employeeId = 0L;
        if (authorizationHeader != null) {
                String token = authorizationHeader.replace("Bearer ", "");
                Jwt jwt = jwtDecoder.decode(token);
                employeeId = Long.parseLong(jwt.getClaimAsString("employeeId"));
        }
        
        orderPreparationService.finalizeOrderIfComplete(OrderNumber.from(orderNumber), employeeId);
    }
}