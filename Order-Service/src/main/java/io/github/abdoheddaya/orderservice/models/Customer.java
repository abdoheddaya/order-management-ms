package io.github.abdoheddaya.orderservice.models;

public record Customer(
        String id,
        String name,
        String address,
        String email,
        String phone
) {
}