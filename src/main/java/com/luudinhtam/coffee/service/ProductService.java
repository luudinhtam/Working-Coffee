package com.luudinhtam.coffee.service;

import com.luudinhtam.coffee.entity.Product;
import com.luudinhtam.coffee.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    // Dependency
    private ProductRepo productRepo;

    @Autowired
    public  ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    // CRUD
    // Show all the products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // Search product by name
    public List<Product> getProductsByName(String keyword) {
        return productRepo.searchAllByNameContainingIgnoreCase(keyword);
    }

    // Save a product when create or edit
    // JPA will check if the id already exists or not -> insert or update
    public void saveProduct(Product product) {
        productRepo.save(product);
    }

    // Delete a product
    public void deleteProduct(Product product) {
        productRepo.delete(product);
    }

    // Delete a product by Id
    public void deleteProductById(String id) {
        productRepo.deleteById(id);
    }

    // Get a product by Id
    public Product getProductById(String id) {
        return productRepo.findById(id).get();
    }

    public boolean existsProduct(String id) {
        return productRepo.existsById(id);
    }
}
