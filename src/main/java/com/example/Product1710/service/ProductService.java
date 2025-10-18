package com.example.Product1710.service;

import com.example.Product1710.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product create(Product product);
    Product update(Long id, Product product);
    Product getById(Long id);
    Page<Product> search(Pageable pageable);
    void delete(Long id);
    List<Product> getNewProducts(int days);
    Product sell(Long id, int quantity);
    Product restockProduct(Long id, int quantity);
}
