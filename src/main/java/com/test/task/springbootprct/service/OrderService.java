package com.test.task.springbootprct.service;

import com.test.task.springbootprct.entity.Order;
import com.test.task.springbootprct.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * author: user,
 * date: 22.05.2026
 */

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;

    public Order getOrderById(String id){
        return repository.getOrderById(id);
    }

    public List<Order> getAllOrders(){
        return repository.findAll();
    }

    public String addOrder(Order order) {
        return repository.save(order).getId();
    }

    public void deleteOrder(String id) {
        repository.delete(repository.getOrderById(id));
    }

    public Order updateOrder(Order order) {
        return repository.save(order);
    }
}