package com.example.api.service;

import com.example.api.domain.Product;
import com.example.api.exception.NotFoundException;
import com.example.api.repository.GenericRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    private final GenericRepository<Product, Long> repository;

    public ProductService(GenericRepository<Product, Long> productRepository) {
        this.repository = productRepository;
    }

    public Product create(String name, BigDecimal price) {
        return repository.save(new Product(null, name, price));
    }

    public List<Product> list() {
        return repository.findAll();
    }

    public Product get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto " + id + " não encontrado"));
    }

    public Product update(Long id, String name, BigDecimal price) {
        get(id);
        return repository.save(new Product(id, name, price));
    }

    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Produto " + id + " não encontrado");
        }
    }
}
