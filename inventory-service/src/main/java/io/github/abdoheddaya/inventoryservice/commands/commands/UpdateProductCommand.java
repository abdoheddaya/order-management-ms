package io.github.abdoheddaya.inventoryservice.commands.commands;

import io.github.abdoheddaya.inventoryservice.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateProductCommand(
        @TargetAggregateIdentifier
        String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}