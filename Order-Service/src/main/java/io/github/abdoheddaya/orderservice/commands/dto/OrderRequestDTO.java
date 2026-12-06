package io.github.abdoheddaya.orderservice.commands.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderRequestDTO(
        String customerId,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<OrderItemDTO> items
) {
}