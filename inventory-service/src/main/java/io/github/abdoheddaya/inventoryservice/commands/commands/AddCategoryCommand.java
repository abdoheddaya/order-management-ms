package io.github.abdoheddaya.inventoryservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record AddCategoryCommand(
        @TargetAggregateIdentifier
        String id,
        String name,
        String description
) {
}