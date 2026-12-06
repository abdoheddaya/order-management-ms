package io.github.abdoheddaya.inventoryservice.commands.controllers;

import io.github.abdoheddaya.inventoryservice.commands.commands.AddCategoryCommand;
import io.github.abdoheddaya.inventoryservice.commands.dto.CategoryRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/category")
@RequiredArgsConstructor
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/add")
    public CompletableFuture<String> addCategory(
            @RequestBody CategoryRequestDTO request
    ) {

        return commandGateway.send(
                new AddCategoryCommand(
                        UUID.randomUUID().toString(),
                        request.name(),
                        request.description()
                )
        );
    }
}