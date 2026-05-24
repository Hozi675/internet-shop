package com.example.shop.controller;

import com.example.shop.entity.Category;
import com.example.shop.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryRepository repository;

    @GetMapping
    public List<Category> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public Category create(@RequestBody Category category) { return repository.save(category); }

    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return repository.save(category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}