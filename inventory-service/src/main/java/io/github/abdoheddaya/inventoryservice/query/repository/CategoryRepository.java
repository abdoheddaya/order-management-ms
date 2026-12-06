package io.github.abdoheddaya.inventoryservice.query.repository;

import io.github.abdoheddaya.inventoryservice.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, String> {
}