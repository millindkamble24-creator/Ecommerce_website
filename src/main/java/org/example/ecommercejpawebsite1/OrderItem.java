package org.example.ecommercejpawebsite1;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    private Long id;
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private Double price;
}
