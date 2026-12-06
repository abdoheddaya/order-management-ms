package io.github.abdoheddaya.inventoryservice.query.repository;

import io.github.abdoheddaya.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, String> {
}