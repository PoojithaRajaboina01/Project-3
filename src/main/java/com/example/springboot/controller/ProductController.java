package com.example.springboot.controller;

import com.example.springboot.entity.Product;
import com.example.springboot.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // Insert product
    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // Get product by id
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}