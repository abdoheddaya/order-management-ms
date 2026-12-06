package io.github.abdoheddaya.inventoryservice.query.controllers;

import io.github.abdoheddaya.inventoryservice.query.entities.*;
import io.github.abdoheddaya.inventoryservice.query.queries.*;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
@RequiredArgsConstructor
public class InventoryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/categories/all")
    public CompletableFuture<List<Category>> getAllCategories() {

        return queryGateway.query(
                new GetAllCategoriesQuery(),
                ResponseTypes.instanceOf(CategoriesResponse.class)
        ).thenApply(CategoriesResponse::items);
    }

    @GetMapping("/products/all")
    public CompletableFuture<List<Product>> getAllProducts() {

        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.instanceOf(ProductsResponse.class)
        ).thenApply(ProductsResponse::items);
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<ResponseEntity<Product>> getProduct(
            @PathVariable String id
    ) {

        return queryGateway.query(
                new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(Product.class)
        ).thenApply(product -> {

            if (product == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(product);
        });
    }
}
