package com.luudinhtam.coffee.controller;

import com.luudinhtam.coffee.entity.Category;
import com.luudinhtam.coffee.entity.Product;
import com.luudinhtam.coffee.service.CategoryService;
import com.luudinhtam.coffee.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public String showList(Model model) {

        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);

        return "products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(Model model, @PathVariable("id") String id) {

        Product product = productService.getProductById(id);
        List<Category> categories = categoryService.getAllCategories();

        model.addAttribute("product", product);
        model.addAttribute("categories", categories);

        return "product-form";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {

        Product product = new Product();
        product.setCategory(new Category()); // Avoid null
        List<Category> categories = categoryService.getAllCategories();


        model.addAttribute("product", product);
        model.addAttribute("categories", categories);

        return "product-form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product) {

        // TODO: Validate data

        productService.saveProduct(product);

        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") String id) {

        productService.deleteProductById(id);

        return "redirect:/products";
    }

}
