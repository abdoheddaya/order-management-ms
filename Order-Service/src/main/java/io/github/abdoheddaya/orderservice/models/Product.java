package io.github.abdoheddaya.orderservice.models;

public record Product(
        String id,
        String name,
        double price,
        int quantity,
        String status
) {
}