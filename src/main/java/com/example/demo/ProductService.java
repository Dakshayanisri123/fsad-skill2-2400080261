package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // CREATE
    public Product addProduct(Product p) {
        return repo.save(p);
    }

    // READ
    public Product getProduct(int id) {
        return repo.findById(id).orElse(null);
    }

    // READ ALL
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // UPDATE
    public Product updateProduct(int id, Product newProduct) {
        Product p = repo.findById(id).orElse(null);
        if (p != null) {
            p.setPrice(newProduct.getPrice());
            p.setQuantity(newProduct.getQuantity());
            return repo.save(p);
        }
        return null;
    }

    // DELETE
    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}