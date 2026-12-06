package io.github.abdoheddaya.inventoryservice.events;

public record CategoryCreatedEvent(
        String id,
        String name,
        String description
) {
}