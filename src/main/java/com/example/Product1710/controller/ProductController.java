package com.example.Product1710.controller;

import com.example.Product1710.dto.SellRequest;
import com.example.Product1710.model.Product;
import com.example.Product1710.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    @Autowired
    public ProductController(ProductService service) { this.service = service; }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return service.getAll();
    }

    @PostMapping
    public Product create(@Valid @RequestBody Product product) {
        return service.create(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product product) {
        return service.update(id, product);
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }


    @GetMapping
    public Page<Product> search(Pageable pageable) {
        return service.search(pageable);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/new")
    public List<Product> getNewProducts() {
        return service.getNewProducts(15);
    }

    @PostMapping("/{id}/sell")
    public Product sell(@PathVariable Long id, @Valid @RequestBody SellRequest req) {
        return service.sell(id, req.getQuantity());
    }
    @PostMapping("/{id}/restock")
    public Product restockProduct(@PathVariable Long id, @Valid @RequestBody SellRequest req) {
        return service.sell(id, req.getQuantity());
    }

}
