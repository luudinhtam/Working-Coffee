package com.luudinhtam.coffee.controller;

import com.luudinhtam.coffee.entity.Account;
import com.luudinhtam.coffee.entity.Category;
import com.luudinhtam.coffee.entity.Product;
import com.luudinhtam.coffee.service.CategoryService;
import com.luudinhtam.coffee.service.ProductService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public String showList(@RequestParam(value = "keyword", required = false, defaultValue = "") String keyword, Model model, HttpSession session) {

        //
        Account account = (Account) session.getAttribute("account");
        if(account == null){
            return "redirect:/login"; // Change url to /login
        }

        List<Product> products;

        // Validate keyword
        if (keyword != null && !keyword.isEmpty()) {
            products = productService.getProductsByName(keyword);
            model.addAttribute("products", products);
            model.addAttribute("keyword", keyword);

        } else {
            products = productService.getAllProducts();
            model.addAttribute("products", products);
        }

        return "products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(RedirectAttributes redirectAttributes, HttpSession session, Model model, @PathVariable("id") String id) {

        // TODO: Code is still BAD SMELLS (Robert C. Martin -> SOLID, CLEAN CODE)
        // TODO: Refactor, decompose function, optimize code

        Account account = (Account) session.getAttribute("account");
        if(account == null){
            return "redirect:/login";
        }
        if (account.getRole() != 1) {
            redirectAttributes.addFlashAttribute("message", "You are not allowed to edit!");
            return "redirect:/products";
        }

        Product product = productService.getProductById(id);
        List<Category> categories = categoryService.getAllCategories();

        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        // A flag to differentiate between Edit and New status
        model.addAttribute("formMode", "edit");

        return "product-form";
    }

    @GetMapping("/new")
    public String showCreateForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {

        Account account = (Account) session.getAttribute("account");
        if(account == null){
            return "redirect:/login";
        }
        // TODO: use ENUM
        if (account.getRole() != 1) { // Only admin can create a new product
            redirectAttributes.addFlashAttribute("message", "You are not allowed to create!");
            return "redirect:/products";
        }

        Product product = new Product();
        product.setCategory(new Category()); // Avoid null
        List<Category> categories = categoryService.getAllCategories();


        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        // A flag to differentiate between Edit and New status
        model.addAttribute("formMode", "new");

        return "product-form";
    }

    @PostMapping("/save")
    // Bean Validation can only be used when I use Binding Object
    // Block in both head and tail of process that binding data from form to object
    // @Valid to activate validation, if invalid, result will be written to bindingResult (Automatically added into model)
    public String saveProduct(RedirectAttributes redirectAttributes, HttpSession session, @Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model model, @RequestParam("mode") String formMode) {

        Account account = (Account) session.getAttribute("account");
        if(account == null){
            return "redirect:/login";
        }
        if (account.getRole() != 1) {
            redirectAttributes.addFlashAttribute("message", "You are not allowed to save!");
            return "redirect:/products";
        }

        List<Category> categories = categoryService.getAllCategories();

        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categories);
            model.addAttribute("formMode", formMode);

            return "product-form";
        }

        // TODO: Validate Id
        String id = product.getId();

        if (("new").equals(formMode)) {
            if (productService.existsProduct(id)) {
                // Duplicate Id
                model.addAttribute("categories", categories);
                model.addAttribute("formMode", formMode);
                model.addAttribute("duplicated", "Duplicated Id! Please try another one!");
                return "product-form";
            }
        }

        // Not duplicated Id and mode is Edit
        productService.saveProduct(product);

        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(RedirectAttributes redirectAttributes, HttpSession session, @PathVariable("id") String id) {

        Account account = (Account) session.getAttribute("account");
        if(account == null){
            return "redirect:/login";
        }
        if (account.getRole() != 1) {
            redirectAttributes.addFlashAttribute("message", "You are not allowed to delete!");
            return "redirect:/products";
        }

        productService.deleteProductById(id);

        return "redirect:/products";
    }

}
