package com.example.inventory.controller;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    @GetMapping("/search/{keyword}")
    public List<Product> searchByKeyword(@PathVariable String keyword) {
        return repository.findByNameContaining(keyword);
    }

    @GetMapping("/range")
    public List<Product> getInRange(@RequestParam double min, @RequestParam double max) {
        return repository.findProductsInPriceRange(min, max);
    }

    @DeleteMapping("/delete-below/{price}")
    public void deleteBelowPrice(@PathVariable double price) {
        repository.deleteLowPriced(price);
    }
}
