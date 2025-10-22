package com.ordermanagement.withdrawal.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Client {
    private Long clientId;
    private String name;
}

