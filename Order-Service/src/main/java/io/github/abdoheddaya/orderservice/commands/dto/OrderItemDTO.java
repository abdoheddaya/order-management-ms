package io.github.abdoheddaya.orderservice.commands.dto;

public record OrderItemDTO(
        String id,
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {
}