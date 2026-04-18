package com.alejandromax.tienda.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("totalProductos", 124);
        model.addAttribute("totalClientes", 45);
        model.addAttribute("totalUsuarios", 12);
        return "home"; // Nombre de tu archivo home.html
    }
}