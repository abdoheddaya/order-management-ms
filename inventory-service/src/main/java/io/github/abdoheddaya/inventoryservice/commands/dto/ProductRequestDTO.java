package io.github.abdoheddaya.inventoryservice.commands.dto;

import io.github.abdoheddaya.inventoryservice.enums.ProductStatus;

public record ProductRequestDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}