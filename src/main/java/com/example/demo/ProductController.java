package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // CREATE
    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.addProduct(p);
    }

    // READ ONE
    @GetMapping("/{id}")
    public Product get(@PathVariable int id) {
        return service.getProduct(id);
    }

    // READ ALL
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Product update(@PathVariable int id, @RequestBody Product p) {
        return service.updateProduct(id, p);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.deleteProduct(id);
        return "Deleted Successfully";
    }
}