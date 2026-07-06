package com.training.apitraining.controller;

import com.training.apitraining.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerRepository repository;

    @GetMapping
    public Object getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Object getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }
}
