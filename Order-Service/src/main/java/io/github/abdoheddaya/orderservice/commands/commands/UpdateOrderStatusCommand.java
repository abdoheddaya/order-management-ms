package io.github.abdoheddaya.orderservice.commands.commands;

import io.github.abdoheddaya.orderservice.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateOrderStatusCommand(

        @TargetAggregateIdentifier
        String id,

        OrderStatus status

) {
}