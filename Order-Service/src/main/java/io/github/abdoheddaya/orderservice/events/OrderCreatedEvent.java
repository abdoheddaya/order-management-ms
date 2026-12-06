package io.github.abdoheddaya.orderservice.events;

import io.github.abdoheddaya.orderservice.commands.dto.OrderItemDTO;
import io.github.abdoheddaya.orderservice.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(
        String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderItemDTO> items
) {
}