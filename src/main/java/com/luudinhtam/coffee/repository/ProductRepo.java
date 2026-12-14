package com.luudinhtam.coffee.repository;

import com.luudinhtam.coffee.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product, String> {

    // Derived Query Method
    public List<Product> searchAllByNameContainingIgnoreCase(String name);
}
