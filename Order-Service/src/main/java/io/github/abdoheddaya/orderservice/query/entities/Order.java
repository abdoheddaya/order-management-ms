package io.github.abdoheddaya.orderservice.query.entities;

import io.github.abdoheddaya.orderservice.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    private String id;

    private LocalDate orderDate;

    private LocalDate deliveryDate;

    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String customerId;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    public double getTotalAmount() {

        return items.stream()
                .mapToDouble(OrderItem::getAmount)
                .sum();
    }
}