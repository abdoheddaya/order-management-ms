package io.github.abdoheddaya.orderservice.query.handlers;

import io.github.abdoheddaya.orderservice.commands.dto.OrderItemDTO;
import io.github.abdoheddaya.orderservice.events.*;
import io.github.abdoheddaya.orderservice.query.entities.*;
import io.github.abdoheddaya.orderservice.query.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@ProcessingGroup("orders")
public class OrderEventHandler {

    private final OrderRepository orderRepository;

    @EventHandler
    public void on(OrderCreatedEvent event) {

        Order order = Order.builder()
                .id(event.id())
                .customerId(event.customerId())
                .orderDate(event.orderDate())
                .deliveryDate(event.deliveryDate())
                .deliveryAddress(event.deliveryAddress())
                .status(event.status())
                .build();

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemDTO dto : event.items()) {

            OrderItem item = OrderItem.builder()
                    .id(dto.id())
                    .productId(dto.productId())
                    .quantity(dto.quantity())
                    .unitPrice(dto.unitPrice())
                    .discount(dto.discount())
                    .order(order)
                    .build();

            items.add(item);
        }

        order.setItems(items);

        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {

        Order order = orderRepository
                .findById(event.id())
                .orElseThrow(() ->
                        new RuntimeException("Order not found")
                );

        order.setStatus(event.status());

        orderRepository.save(order);
    }
}