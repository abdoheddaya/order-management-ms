package io.github.abdoheddaya.customerservice.commands.controllers;

import io.github.abdoheddaya.customerservice.commands.commands.*;
import io.github.abdoheddaya.customerservice.commands.dto.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customer")
@RequiredArgsConstructor
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/add")
    public CompletableFuture<String> addCustomer(
            @RequestBody AddCustomerRequestDTO request) {

        String id = UUID.randomUUID().toString();

        return commandGateway.send(
                new AddCustomerCommand(
                        id,
                        request.name(),
                        request.address(),
                        request.email(),
                        request.phone()
                )
        );
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<Void> updateCustomer(
            @PathVariable String id,
            @RequestBody UpdateCustomerRequestDTO request) {

        return commandGateway.send(
                new UpdateCustomerCommand(
                        id,
                        request.name(),
                        request.address(),
                        request.email(),
                        request.phone()
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<Void> deleteCustomer(
            @PathVariable String id) {

        return commandGateway.send(
                new DeleteCustomerCommand(id)
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(
            Exception exception) {

        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }
}
