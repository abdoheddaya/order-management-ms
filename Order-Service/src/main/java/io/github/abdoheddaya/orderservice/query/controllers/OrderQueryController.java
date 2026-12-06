package io.github.abdoheddaya.orderservice.query.controllers;

import io.github.abdoheddaya.orderservice.query.entities.Order;
import io.github.abdoheddaya.orderservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/orders")
@RequiredArgsConstructor
public class OrderQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Order>> getAllOrders() {

        return queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.instanceOf(OrdersResponse.class)
        ).thenApply(OrdersResponse::items);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Order>> getOrder(
            @PathVariable String id
    ) {

        return queryGateway.query(
                new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(Order.class)
        ).thenApply(order -> {

            if (order == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(order);
        });
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<Order>> getOrdersByCustomer(
            @PathVariable String customerId
    ) {

        return queryGateway.query(
                new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.instanceOf(OrdersResponse.class)
        ).thenApply(OrdersResponse::items);
    }
}
