package com.test.task.springbootprct.repository;

import com.test.task.springbootprct.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * author: user,
 * date: 22.05.2026
 */

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
    Order getOrderById(String id);
}
