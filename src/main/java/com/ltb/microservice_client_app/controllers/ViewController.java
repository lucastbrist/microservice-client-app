package com.ltb.microservice_client_app.controllers;

import com.ltb.microservice_client_app.models.User;
import com.ltb.microservice_client_app.services.ItemService;
import com.ltb.microservice_client_app.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ViewController {

    @Autowired
    ItemService itemService;

    @Autowired
    UserService userService;

    @GetMapping("/items")
    public String displayItems(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "item-list";
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {
        User newUser = new User();
        model.addAttribute("newUser", newUser);
        return "register";
    }

    @PostMapping("/register")
    public void register(@ModelAttribute("newUser") User newUser) {
        userService.createNewUser(newUser);
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/cart")
    public String showCart() {
        return "cart";
    }

}
