package io.github.abdoheddaya.customerservice.query.queries;

import io.github.abdoheddaya.customerservice.query.entities.Customer;
import java.util.List;

public record CustomersResponse(List<Customer> items) {
}
