package io.github.abdoheddaya.orderservice.commands.controllers;

import io.github.abdoheddaya.orderservice.commands.commands.*;
import io.github.abdoheddaya.orderservice.commands.dto.*;
import io.github.abdoheddaya.orderservice.enums.OrderStatus;

import lombok.RequiredArgsConstructor;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import io.github.abdoheddaya.orderservice.clients.*;
import io.github.abdoheddaya.orderservice.models.*;
import feign.FeignException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/order")
@RequiredArgsConstructor
public class OrderCommandController {

    private final CommandGateway commandGateway;
    private final CustomerRestClient customerRestClient;

    private final InventoryRestClient inventoryRestClient;

    @PostMapping("/add")
    public CompletableFuture<String> createOrder(
            @RequestBody OrderRequestDTO request
    ) {

        String orderId = UUID.randomUUID().toString();

        if (request.customerId() == null ||
                request.customerId().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer is required"
            );
        }

        if (request.items() == null ||
                request.items().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order items are required"
            );
        }

        // Vérifier le client

        try {

            Customer customer = customerRestClient
                    .findCustomerById(request.customerId());

            if (customer == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Customer not found"
                );
            }

        } catch (FeignException.NotFound e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer not found"
            );

        } catch (FeignException e) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer-Service unavailable"
            );
        }

        // Vérifier les produits

        List<OrderItemDTO> items = new ArrayList<>();

        Map<String, Integer> requestedQuantities =
                new HashMap<>();

        for (OrderItemDTO item : request.items()) {

            if (item.productId() == null ||
                    item.productId().isBlank() ||
                    item.quantity() <= 0) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid order item"
                );
            }

            Product product;

            try {

                product = inventoryRestClient
                        .findProductById(item.productId());

            } catch (FeignException.NotFound e) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Product not found: " + item.productId()
                );

            } catch (FeignException e) {

                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "Inventory-Service unavailable"
                );
            }

            if (product == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Product not found"
                );
            }

            if (!"DISPONIBLE".equals(product.status())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Product unavailable"
                );
            }

            int totalRequested = requestedQuantities.merge(
                    product.id(),
                    item.quantity(),
                    Integer::sum
            );

            if (product.quantity() < totalRequested) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Insufficient stock for product: "
                                + product.name()
                );
            }

            items.add(
                    new OrderItemDTO(
                            UUID.randomUUID().toString(),
                            product.id(),
                            item.quantity(),
                            product.price(),
                            item.discount()
                    )
            );
        }

        // Envoyer la commande vers Axon

        return commandGateway.send(
                new CreateOrderCommand(
                        orderId,
                        request.customerId(),
                        LocalDate.now(),
                        request.deliveryDate(),
                        request.deliveryAddress(),
                        items
                )
        );
    }
    @PutMapping("/status/{id}")
    public CompletableFuture<Void> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateStatusDTO request
    ) {

        return commandGateway.send(
                new UpdateOrderStatusCommand(
                        id,
                        request.status()
                )
        );
    }

    @PutMapping("/cancel/{id}")
    public CompletableFuture<Void> cancelOrder(
            @PathVariable String id
    ) {

        return commandGateway.send(
                new UpdateOrderStatusCommand(
                        id,
                        OrderStatus.ABANDONNEE
                )
        );
    }
}