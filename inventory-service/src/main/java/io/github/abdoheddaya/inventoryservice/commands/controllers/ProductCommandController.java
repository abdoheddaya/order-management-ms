package io.github.abdoheddaya.inventoryservice.commands.controllers;

import io.github.abdoheddaya.inventoryservice.commands.commands.*;
import io.github.abdoheddaya.inventoryservice.commands.dto.ProductRequestDTO;
import io.github.abdoheddaya.inventoryservice.query.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/product")
@RequiredArgsConstructor
public class ProductCommandController {

    private final CommandGateway commandGateway;
    private final CategoryRepository categoryRepository;

    @PostMapping("/add")
    public CompletableFuture<String> addProduct(
            @RequestBody ProductRequestDTO request
    ) {

        checkCategory(request.categoryId());

        return commandGateway.send(
                new AddProductCommand(
                        UUID.randomUUID().toString(),
                        request.name(),
                        request.price(),
                        request.quantity(),
                        request.status(),
                        request.categoryId()
                )
        );
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<Void> updateProduct(
            @PathVariable String id,
            @RequestBody ProductRequestDTO request
    ) {

        checkCategory(request.categoryId());

        return commandGateway.send(
                new UpdateProductCommand(
                        id,
                        request.name(),
                        request.price(),
                        request.quantity(),
                        request.status(),
                        request.categoryId()
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<Void> deleteProduct(
            @PathVariable String id
    ) {

        return commandGateway.send(
                new DeleteProductCommand(id)
        );
    }

    private void checkCategory(String categoryId) {

        if (categoryId == null ||
                !categoryRepository.existsById(categoryId)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Category not found"
            );
        }
    }
}