package io.github.abdoheddaya.inventoryservice.query.handlers;

import io.github.abdoheddaya.inventoryservice.query.entities.*;
import io.github.abdoheddaya.inventoryservice.query.queries.*;
import io.github.abdoheddaya.inventoryservice.query.repository.*;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryQueryHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @QueryHandler
    public List<Category> handle(GetAllCategoriesQuery query) {

        return categoryRepository.findAll();
    }

    @QueryHandler
    public List<Product> handle(GetAllProductsQuery query) {

        return productRepository.findAll();
    }

    @QueryHandler
    public Product handle(GetProductByIdQuery query) {

        return productRepository.findById(query.id())
                .orElse(null);
    }
}