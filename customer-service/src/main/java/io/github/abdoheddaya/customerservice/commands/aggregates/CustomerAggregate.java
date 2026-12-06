package io.github.abdoheddaya.customerservice.commands.aggregates;

import io.github.abdoheddaya.customerservice.commands.commands.*;
import io.github.abdoheddaya.customerservice.events.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import lombok.NoArgsConstructor;

@Aggregate
@NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String address;
    private String email;
    private String phone;

    // Création du client
    @CommandHandler
    public CustomerAggregate(AddCustomerCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name is required"
            );
        }

        if (command.email() == null || !command.email().contains("@")) {
            throw new IllegalArgumentException(
                    "Invalid email"
            );
        }

        AggregateLifecycle.apply(
                new CustomerCreatedEvent(
                        command.id(),
                        command.name(),
                        command.address(),
                        command.email(),
                        command.phone()
                )
        );
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {

        this.id = event.id();
        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }

    // Modification du client
    @CommandHandler
    public void handle(UpdateCustomerCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name is required"
            );
        }

        if (command.email() == null || !command.email().contains("@")) {
            throw new IllegalArgumentException(
                    "Invalid email"
            );
        }

        AggregateLifecycle.apply(
                new CustomerUpdatedEvent(
                        command.id(),
                        command.name(),
                        command.address(),
                        command.email(),
                        command.phone()
                )
        );
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {

        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }

    // Suppression du client
    @CommandHandler
    public void handle(DeleteCustomerCommand command) {

        AggregateLifecycle.apply(
                new CustomerDeletedEvent(command.id())
        );
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {

        AggregateLifecycle.markDeleted();
    }
}
