package com.example.gestion_notes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    
    @GetMapping("/main")
    public String index(Model model) {
        model.addAttribute("pageTitle", "Accueil - Gestion des Notes");
        return "index";
    }
    
    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("pageTitle", "Menu Principal");
        return "menu";
    }
}