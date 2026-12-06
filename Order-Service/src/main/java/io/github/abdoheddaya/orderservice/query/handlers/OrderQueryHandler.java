package io.github.abdoheddaya.orderservice.query.handlers;

import io.github.abdoheddaya.orderservice.query.entities.Order;
import io.github.abdoheddaya.orderservice.query.queries.*;
import io.github.abdoheddaya.orderservice.query.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderQueryHandler {

    private final OrderRepository orderRepository;

    @QueryHandler
    public OrdersResponse handle(GetAllOrdersQuery query) {

        return new OrdersResponse(orderRepository.findAll());
    }

    @QueryHandler
    public Order handle(GetOrderByIdQuery query) {

        return orderRepository.findById(query.id())
                .orElse(null);
    }

    @QueryHandler
    public OrdersResponse handle(
            GetOrdersByCustomerQuery query
    ) {

        return new OrdersResponse(orderRepository.findByCustomerId(
                query.customerId()
        ));
    }
}
