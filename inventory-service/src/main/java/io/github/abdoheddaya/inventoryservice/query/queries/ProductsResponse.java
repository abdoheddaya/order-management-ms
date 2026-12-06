package io.github.abdoheddaya.inventoryservice.query.queries;

import io.github.abdoheddaya.inventoryservice.query.entities.Product;
import java.util.List;

public record ProductsResponse(List<Product> items) {
}
