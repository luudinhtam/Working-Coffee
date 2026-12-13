package com.luudinhtam.coffee.service;

import com.luudinhtam.coffee.entity.Category;
import com.luudinhtam.coffee.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private CategoryRepo categoryRepo;

    @Autowired // Done at dependency injection. Just use it :))
    public CategoryService (CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    // CRUD, use Derived Query Methods
    // Save
    public void saveCategory(Category category) {
        categoryRepo.save(category);
    }

    // Show all categories in drop-down menu
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

}
