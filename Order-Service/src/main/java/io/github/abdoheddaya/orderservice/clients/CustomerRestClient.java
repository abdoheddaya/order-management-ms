package io.github.abdoheddaya.orderservice.clients;

import io.github.abdoheddaya.orderservice.models.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {

    @GetMapping("/query/customers/{id}")
    Customer findCustomerById(
            @PathVariable("id") String id
    );
}