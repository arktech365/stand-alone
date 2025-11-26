package com.sena.proyecto.controller;

import com.sena.proyecto.model.Producto;
import com.sena.proyecto.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private ProductoService productoService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Producto> productos = productoService.obtenerDisponibles();
        model.addAttribute("productos", productos);
        model.addAttribute("titulo", "ShopCart - Inicio");
        return "home/index";
    }
    
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("titulo", "Acerca de ShopCart");
        return "home/about";
    }
}