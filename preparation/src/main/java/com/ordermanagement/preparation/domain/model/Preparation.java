package com.ordermanagement.preparation.domain.model;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@EqualsAndHashCode
public class Preparation {

    private Long id;
    private Integer orderId;
    private Long employeeId;
    private LocalDateTime prepareAt;
}