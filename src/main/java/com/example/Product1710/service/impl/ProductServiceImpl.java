package com.example.Product1710.service.impl;

import com.example.Product1710.exception.ResourceNotFoundException;
import com.example.Product1710.model.Product;
import com.example.Product1710.repository.ProductRepository;
import com.example.Product1710.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    @Autowired
    public ProductServiceImpl(ProductRepository repo) { this.repo = repo; }

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product create(Product product) {
        product.setId(null);
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        Product exist = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        exist.setName(product.getName());
        exist.setDescription(product.getDescription());
        exist.setPrice(product.getPrice());
        exist.setStock(product.getStock());
        return repo.save(exist);
    }

    @Override
    public Product getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }

    @Override
    public Page<Product> search(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Product not found: " + id);
        repo.deleteById(id);
    }

    @Override
    public List<Product> getNewProducts(int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return repo.findByCreatedAtAfter(cutoff);
    }

    @Override
    @Transactional
    public Product sell(Long id, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        if (p.getStock() < quantity) throw new IllegalArgumentException("Not enough stock");
        p.setStock(p.getStock() - quantity);
        return repo.save(p);
    }

    @Override
    @Transactional
    public Product restockProduct(Long id, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        if (p.getStock() < quantity) throw new IllegalArgumentException("Not enough stock");
        p.setStock(p.getStock() + quantity);
        return repo.save(p);
    }


}
