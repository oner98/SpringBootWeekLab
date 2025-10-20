package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    private final ProductRepository repository;

    public DataLoader(ProductRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        repository.save(new Product(null, "Laptop", "Electronics", 1200));
        repository.save(new Product(null, "Book", "Education", 40));
        repository.save(new Product(null, "Phone", "Electronics", 800));
    }
}
