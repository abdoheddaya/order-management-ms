package io.github.abdoheddaya.customerservice.events;

public record CustomerUpdatedEvent(
        String id,
        String name,
        String address,
        String email,
        String phone
) {
}