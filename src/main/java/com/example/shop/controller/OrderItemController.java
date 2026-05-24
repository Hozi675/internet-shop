package com.example.shop.controller;

import com.example.shop.entity.OrderItem;
import com.example.shop.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@RequiredArgsConstructor
public class OrderItemController {
    private final OrderItemRepository repository;

    @GetMapping
    public List<OrderItem> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public OrderItem getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public OrderItem create(@RequestBody OrderItem item) { return repository.save(item); }

    @PutMapping("/{id}")
    public OrderItem update(@PathVariable Long id, @RequestBody OrderItem item) {
        item.setId(id);
        return repository.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}