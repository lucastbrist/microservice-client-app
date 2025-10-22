package com.ltb.microservice_client_app.controllers;

import com.ltb.microservice_client_app.models.CartItem;
import com.ltb.microservice_client_app.models.User;
import com.ltb.microservice_client_app.services.CartService;
import com.ltb.microservice_client_app.services.ItemService;
import com.ltb.microservice_client_app.services.MyUserDetailsService;
import com.ltb.microservice_client_app.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class ViewController {

    @Autowired
    ItemService itemService;

    @Autowired
    UserService userService;

    @Autowired
    CartService cartService;

    @Autowired
    MyUserDetailsService userDetailsService;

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
    public String register(@ModelAttribute("newUser") User newUser, Model model) {
        try {
            User created = userService.createNewUser(newUser);
            if (created != null) {
                model.addAttribute("username", created.getUsername());
                return "register-success";
            } else {
                model.addAttribute("errorMessage", "Account registration failed. Please try again.");
                return "register-failure";
            }
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register-failure";
        }
    }

//    @PostMapping("/register")
//    public void register(@ModelAttribute("newUser") User newUser) {
//        userService.createNewUser(newUser);
//    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/cart")
    public String showCart(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<CartItem> items = cartService.enrichCart((userDetails.getUsername()));
        model.addAttribute("items", items);
        return "cart";
    }

    @PostMapping("/cart/add")
    public String addToCart(@AuthenticationPrincipal UserDetails userDetails, Long cartItemId) {
        cartService.addCartItem(userDetails.getUsername(), cartItemId);
        return "redirect:/cart";
    }

    @PostMapping("/cart/minus")
    public String minusFromCart(@AuthenticationPrincipal UserDetails userDetails, Long cartItemId) {
        if (!cartService.getCart(userDetails.getUsername()).getItems().isEmpty()) {
            cartService.minusCartItem(userDetails.getUsername(), cartItemId, -1);
        }
        return "redirect:/cart";
    }

}
