package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Dock {
    private Long id;
    private Integer number;
    private Integer x;
    private Integer y;
    private Integer length;
    private Integer width;
    private Boolean available;
}