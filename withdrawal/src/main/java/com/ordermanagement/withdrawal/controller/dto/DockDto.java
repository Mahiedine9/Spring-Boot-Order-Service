package com.ordermanagement.withdrawal.controller.dto;

import lombok.Builder;

@Builder
public record DockDto(int number, int x, int y, int length, int width) {}
