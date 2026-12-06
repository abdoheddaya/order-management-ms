package io.github.abdoheddaya.orderservice.query.repository;

import io.github.abdoheddaya.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface OrderRepository
        extends JpaRepository<Order, String> {

    @Override
    @EntityGraph(attributePaths = "items")
    List<Order> findAll();

    @Override
    @EntityGraph(attributePaths = "items")
    Optional<Order> findById(String id);

    @EntityGraph(attributePaths = "items")
    List<Order> findByCustomerId(String customerId);
}