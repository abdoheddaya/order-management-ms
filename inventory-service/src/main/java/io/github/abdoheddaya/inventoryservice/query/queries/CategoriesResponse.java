package io.github.abdoheddaya.inventoryservice.query.queries;

import io.github.abdoheddaya.inventoryservice.query.entities.Category;
import java.util.List;

/** Retains the element type when Jackson serializes an Axon query response. */
public record CategoriesResponse(List<Category> items) {
}
