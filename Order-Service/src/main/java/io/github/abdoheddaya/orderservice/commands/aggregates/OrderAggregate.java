package io.github.abdoheddaya.orderservice.commands.aggregates;

import io.github.abdoheddaya.orderservice.commands.commands.*;
import io.github.abdoheddaya.orderservice.commands.dto.OrderItemDTO;
import io.github.abdoheddaya.orderservice.enums.OrderStatus;
import io.github.abdoheddaya.orderservice.events.*;

import lombok.NoArgsConstructor;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String id;

    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderItemDTO> items;

    // Création de la commande

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {

        if (command.customerId() == null ||
                command.customerId().isBlank()) {

            throw new IllegalArgumentException(
                    "Customer is required"
            );
        }

        if (command.deliveryAddress() == null ||
                command.deliveryAddress().isBlank()) {

            throw new IllegalArgumentException(
                    "Delivery address is required"
            );
        }

        if (command.orderDate() == null ||
                command.deliveryDate() == null ||
                command.deliveryDate().isBefore(command.orderDate())) {

            throw new IllegalArgumentException(
                    "Invalid delivery date"
            );
        }

        if (command.items() == null ||
                command.items().isEmpty()) {

            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        for (OrderItemDTO item : command.items()) {

            if (item.productId() == null ||
                    item.productId().isBlank()) {

                throw new IllegalArgumentException(
                        "Product is required"
                );
            }

            if (item.quantity() <= 0) {

                throw new IllegalArgumentException(
                        "Quantity must be positive"
                );
            }

            if (!Double.isFinite(item.unitPrice()) ||
                    item.unitPrice() <= 0) {

                throw new IllegalArgumentException(
                        "Unit price must be positive"
                );
            }

            if (!Double.isFinite(item.discount()) ||
                    item.discount() < 0 ||
                    item.discount() > 100) {

                throw new IllegalArgumentException(
                        "Discount must be between 0 and 100"
                );
            }
        }

        AggregateLifecycle.apply(
                new OrderCreatedEvent(
                        command.id(),
                        command.customerId(),
                        command.orderDate(),
                        command.deliveryDate(),
                        command.deliveryAddress(),
                        OrderStatus.CREE,
                        command.items()
                )
        );
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {

        this.id = event.id();
        this.customerId = event.customerId();
        this.orderDate = event.orderDate();
        this.deliveryDate = event.deliveryDate();
        this.deliveryAddress = event.deliveryAddress();
        this.status = event.status();
        this.items = event.items();
    }

    // Modification du statut

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {

        if (!isValidTransition(this.status, command.status())) {

            throw new IllegalArgumentException(
                    "Invalid status transition: "
                            + this.status + " -> " + command.status()
            );
        }

        AggregateLifecycle.apply(
                new OrderStatusUpdatedEvent(
                        command.id(),
                        command.status()
                )
        );
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {

        this.status = event.status();
    }

    // Validation du changement de statut

    private boolean isValidTransition(
            OrderStatus current,
            OrderStatus next
    ) {

        if (next == null || current == null) {
            return false;
        }

        return switch (current) {

            case CREE ->
                    next == OrderStatus.ACTIVE ||
                            next == OrderStatus.ABANDONNEE;

            case ACTIVE ->
                    next == OrderStatus.EN_PREPARATION ||
                            next == OrderStatus.ABANDONNEE;

            case EN_PREPARATION ->
                    next == OrderStatus.EXPEDIEE ||
                            next == OrderStatus.ABANDONNEE;

            case EXPEDIEE ->
                    next == OrderStatus.LIVREE;

            case LIVREE, ABANDONNEE -> false;
        };
    }
}