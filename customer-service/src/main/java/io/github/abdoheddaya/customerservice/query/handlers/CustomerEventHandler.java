package io.github.abdoheddaya.customerservice.query.handlers;

import io.github.abdoheddaya.customerservice.events.*;
import io.github.abdoheddaya.customerservice.query.entities.Customer;
import io.github.abdoheddaya.customerservice.query.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
@ProcessingGroup("customer")
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {

        log.info("CustomerCreatedEvent received");

        Customer customer = Customer.builder()
                .id(event.id())
                .name(event.name())
                .address(event.address())
                .email(event.email())
                .phone(event.phone())
                .build();

        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {

        log.info("CustomerUpdatedEvent received");

        Customer customer = customerRepository
                .findById(event.id())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found")
                );

        customer.setName(event.name());
        customer.setAddress(event.address());
        customer.setEmail(event.email());
        customer.setPhone(event.phone());

        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {

        log.info("CustomerDeletedEvent received");

        customerRepository.deleteById(event.id());
    }
}
