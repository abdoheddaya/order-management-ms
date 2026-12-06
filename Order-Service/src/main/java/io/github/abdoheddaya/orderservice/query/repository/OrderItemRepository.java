package io.github.abdoheddaya.orderservice.query.repository;

import io.github.abdoheddaya.orderservice.query.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, String> {
}