package com.ordermanagement.withdrawal.adapters.in.controller.dto;

import com.ordermanagement.withdrawal.domain.model.Coordinate;
import com.ordermanagement.withdrawal.domain.model.DeliveryDock;
import com.ordermanagement.withdrawal.domain.model.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryDockDTO {

    private Integer number;
    private Coordinate coordinate;
    private Size size;
    private Boolean available;

    public static DeliveryDockDTO fromDomain(DeliveryDock dock) {
        return DeliveryDockDTO.builder()
                .number(dock.getNumber())
                .coordinate(dock.getCoordinate())
                .size(dock.getSize())
                .available(dock.isAvailable())
                .build();
    }
}