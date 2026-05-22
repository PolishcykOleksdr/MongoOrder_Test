package com.test.task.springbootprct.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

/**
 * author: user,
 * date: 22.05.2026
 */

@Document(collection = "orders")
@Getter
@Setter
@ToString
public class Order {
    @Id
    private String id;
    private Double totalCost;
    private List<Product> products;
    private LocalDateTime createdAt;
}