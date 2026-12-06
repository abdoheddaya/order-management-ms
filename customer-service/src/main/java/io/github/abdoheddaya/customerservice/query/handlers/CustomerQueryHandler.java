package io.github.abdoheddaya.customerservice.query.handlers;

import io.github.abdoheddaya.customerservice.query.entities.Customer;
import io.github.abdoheddaya.customerservice.query.repository.CustomerRepository;
import io.github.abdoheddaya.customerservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    @QueryHandler
    public CustomersResponse handle(GetAllCustomersQuery query) {

        return new CustomersResponse(customerRepository.findAll());
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {

        return customerRepository.findById(query.id())
                .orElse(null);
    }
}
