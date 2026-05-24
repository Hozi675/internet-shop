package com.example.shop.controller;

import com.example.shop.entity.Order;
import com.example.shop.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderRepository repository;

    @GetMapping
    public List<Order> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public Order create(@RequestBody Order order) { return repository.save(order); }

    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        return repository.save(order);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}