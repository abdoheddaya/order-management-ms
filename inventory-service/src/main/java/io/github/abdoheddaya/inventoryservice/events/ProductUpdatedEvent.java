package io.github.abdoheddaya.inventoryservice.events;

import io.github.abdoheddaya.inventoryservice.enums.ProductStatus;

public record ProductUpdatedEvent(
        String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}