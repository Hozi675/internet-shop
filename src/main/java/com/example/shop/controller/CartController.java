package com.example.shop.controller;

import com.example.shop.entity.Cart;
import com.example.shop.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartRepository repository;

    @GetMapping
    public List<Cart> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Cart getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public Cart create(@RequestBody Cart cart) { return repository.save(cart); }

    @PutMapping("/{id}")
    public Cart update(@PathVariable Long id, @RequestBody Cart cart) {
        cart.setId(id);
        return repository.save(cart);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}