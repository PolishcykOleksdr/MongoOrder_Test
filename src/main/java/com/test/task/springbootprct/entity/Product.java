package com.test.task.springbootprct.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * author: user,
 * date: 22.05.2026
 */

@Document(collection = "products")
@Getter
@Setter
@ToString
public class Product {
    @Id
    private String id;
    private String name;
    private Double price;
}