package io.github.abdoheddaya.orderservice.commands.dto;

import io.github.abdoheddaya.orderservice.enums.OrderStatus;

public record UpdateStatusDTO(
        OrderStatus status
) {
}