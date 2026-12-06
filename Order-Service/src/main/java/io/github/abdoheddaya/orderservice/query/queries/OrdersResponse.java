package io.github.abdoheddaya.orderservice.query.queries;

import io.github.abdoheddaya.orderservice.query.entities.Order;
import java.util.List;

public record OrdersResponse(List<Order> items) {
}
