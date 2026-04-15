package org.example.ecommercejpawebsite1;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jdk.jfr.StackTrace;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="orders")
@Getter
@Setter
public class Order {

    @Id
    private Long id;
    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;
}
