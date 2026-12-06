package io.github.abdoheddaya.orderservice.clients;

import io.github.abdoheddaya.orderservice.models.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
public interface InventoryRestClient {

    @GetMapping("/query/products/{id}")
    Product findProductById(
            @PathVariable("id") String id
    );
}