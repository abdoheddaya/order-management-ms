package io.github.abdoheddaya.inventoryservice.commands.aggregates;

import io.github.abdoheddaya.inventoryservice.commands.commands.AddCategoryCommand;
import io.github.abdoheddaya.inventoryservice.events.CategoryCreatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String description;

    @CommandHandler
    public CategoryAggregate(AddCategoryCommand command) {

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Category name is required"
            );
        }

        AggregateLifecycle.apply(
                new CategoryCreatedEvent(
                        command.id(),
                        command.name(),
                        command.description()
                )
        );
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {

        this.id = event.id();
        this.name = event.name();
        this.description = event.description();
    }
}