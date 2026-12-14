package com.luudinhtam.coffee.controller;

import com.luudinhtam.coffee.entity.Account;
import com.luudinhtam.coffee.service.AccountService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private AccountService accountService;

    @GetMapping({"/", "/login"})
    public String showLogin(){
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }

    @PostMapping("/auth")
    public String login(@RequestParam("email") String email, @RequestParam("password") String password, Model model, HttpSession session){

        Account account = accountService.authenticate(email, password);
        if(account == null){
            model.addAttribute("email", email);
            model.addAttribute("password", password);
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }

        session.setAttribute("account", account);

        return "redirect:/products"; // Avoid resubmission problem
    }

}
