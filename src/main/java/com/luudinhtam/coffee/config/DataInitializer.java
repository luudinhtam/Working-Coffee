package com.luudinhtam.coffee.config;

// Automatically run ONCE when Tomcat runs, IoC Container runs
// Use for create Table, create exist data in Table

import com.luudinhtam.coffee.entity.Account;
import com.luudinhtam.coffee.entity.Category;
import com.luudinhtam.coffee.entity.Product;
import com.luudinhtam.coffee.service.AccountService;
import com.luudinhtam.coffee.service.CategoryService;
import com.luudinhtam.coffee.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    // Need Services help to create table and insert data
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private AccountService accountService;

    @Override
    public void run(String... args) throws Exception {

        accountService.save(new Account("ad@a.com", "ad", 1));
        accountService.save(new Account("st@a.com", "st", 2));
        accountService.save(new Account("mb@a.com", "mb", 3));

        // Create Object, use Service
        // Create table 1 first, N later

        // Category data
        Category category1 = new Category("Bubble Tea", "Good");
        Category category2 = new Category("Coffee", "Very good");
        Category category3 = new Category("Beer", "Not bad");
        Category category4 = new Category("Candy", "Sweet");

        // Product data
        Product product1 = new Product("TS01", "Tra Sua Lai", 79, 39_000);
        Product product2 = new Product("TS02", "Hong Tra Sua", 79, 68_000);
        category1.addProduct(product1);
        category1.addProduct(product2);

        Product product3 = new Product("CF01", "Ca Phe Den", 35, 36_000);
        Product product4 = new Product("CF02", "Ca Phe Sua", 35, 50_000);
        Product product5 = new Product("CF03", "Ca Phe Muoi", 67, 89_000);
        category2.addProduct(product3);
        category2.addProduct(product4);
        category2.addProduct(product5);

        // Use CASCADE ALL
        categoryService.saveCategory(category1);
        categoryService.saveCategory(category2);
        categoryService.saveCategory(category3);
        categoryService.saveCategory(category4);


    }
}
