package com.test.task.springbootprct.controller;

import com.test.task.springbootprct.entity.Order;
import com.test.task.springbootprct.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * author: user,
 * date: 22.05.2026
 */

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @PostMapping("/get/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public Order getByIdOrder(
            @PathVariable String id
    ) {
        return service.getOrderById(id);
    }

    @GetMapping("/getAll")
    @ResponseStatus(code = HttpStatus.OK)
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    @PostMapping("/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public String addOrder(
            @RequestBody Order order
    ) {
        return service.addOrder(order);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public String deleteOrderById(
            @PathVariable String id
    ) {
        service.deleteOrder(id);
        return "Deleted!";
    }

    @PutMapping("/update/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public Order updateOrderById(
            @RequestBody Order order
    ) {
        return service.updateOrder(order);
    }
}