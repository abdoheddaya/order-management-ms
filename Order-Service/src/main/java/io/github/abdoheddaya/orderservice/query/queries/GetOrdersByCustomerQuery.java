package io.github.abdoheddaya.orderservice.query.queries;

public record GetOrdersByCustomerQuery(
        String customerId
) {
}