package com.example.shop.controller;

import com.example.shop.entity.CartItem;
import com.example.shop.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart-items")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemRepository repository;

    @GetMapping
    public List<CartItem> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public CartItem getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public CartItem create(@RequestBody CartItem item) { return repository.save(item); }

    @PutMapping("/{id}")
    public CartItem update(@PathVariable Long id, @RequestBody CartItem item) {
        item.setId(id);
        return repository.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}