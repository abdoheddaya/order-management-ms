package io.github.abdoheddaya.orderservice.events;

import io.github.abdoheddaya.orderservice.enums.OrderStatus;

public record OrderStatusUpdatedEvent(
        String id,
        OrderStatus status
) {
}