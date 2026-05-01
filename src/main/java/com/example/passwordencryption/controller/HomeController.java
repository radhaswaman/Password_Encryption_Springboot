package com.example.passwordencryption.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication,
                            @RequestParam(name = "loginSuccess", defaultValue = "false") boolean loginSuccess,
                            Model model) {
        model.addAttribute("username", authentication.getName());

        if (loginSuccess) {
            model.addAttribute("authResult", "Authentication successful. You are logged in.");
        } else {
            model.addAttribute("authResult", "You are already authenticated.");
        }

        return "dashboard";
    }
}
