package com.portfolio.customerportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortalController {
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Welcome to the Java customer portal");
        return "home";
    }
}
