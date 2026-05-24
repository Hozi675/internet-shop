package com.example.shop.controller;

import com.example.shop.entity.Role;
import com.example.shop.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {
    private final RoleRepository repository;

    @GetMapping
    public List<Role> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Role getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PostMapping
    public Role create(@RequestBody Role role) { return repository.save(role); }

    @PutMapping("/{id}")
    public Role update(@PathVariable Long id, @RequestBody Role role) {
        role.setId(id);
        return repository.save(role);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }
}