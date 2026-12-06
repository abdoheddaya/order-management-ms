package io.github.abdoheddaya.inventoryservice.query.handlers;

import io.github.abdoheddaya.inventoryservice.events.*;
import io.github.abdoheddaya.inventoryservice.query.entities.*;
import io.github.abdoheddaya.inventoryservice.query.repository.*;
import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@ProcessingGroup("inventory")
public class InventoryEventHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {

        Category category = Category.builder()
                .id(event.id())
                .name(event.name())
                .description(event.description())
                .build();

        categoryRepository.save(category);
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {

        Category category = categoryRepository
                .findById(event.categoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found")
                );

        Product product = Product.builder()
                .id(event.id())
                .name(event.name())
                .price(event.price())
                .quantity(event.quantity())
                .status(event.status())
                .category(category)
                .build();

        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {

        Product product = productRepository
                .findById(event.id())
                .orElseThrow(() ->
                        new RuntimeException("Product not found")
                );

        Category category = categoryRepository
                .findById(event.categoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found")
                );

        product.setName(event.name());
        product.setPrice(event.price());
        product.setQuantity(event.quantity());
        product.setStatus(event.status());
        product.setCategory(category);

        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductDeletedEvent event) {

        productRepository.deleteById(event.id());
    }
}