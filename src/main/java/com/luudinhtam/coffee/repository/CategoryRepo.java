package com.luudinhtam.coffee.repository;

import com.luudinhtam.coffee.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// This is Spring Data, > Spring JPA/Hibernate
public interface CategoryRepo extends JpaRepository<Category, Long> {

    // A technique that automatically generate a method and query JUST based on the way we name the method. 
    // Derived Query Method, Query Methods

    List<Category> findCategoriesByNameContainingIgnoreCase(String name);
    

}
