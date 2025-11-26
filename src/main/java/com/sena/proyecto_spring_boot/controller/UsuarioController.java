package com.sena.proyecto.controller;

import com.sena.proyecto.model.Usuario;
import com.sena.proyecto.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("titulo", "Registro - ShopCart");
        return "usuarios/registro";
    }
    
    @PostMapping("/registro")
    public String procesarRegistro(@ModelAttribute Usuario usuario, RedirectAttributes redirect) {
        try {
            usuarioService.guardar(usuario);
            redirect.addFlashAttribute("exito", "Registro exitoso. Ahora puedes iniciar sesión.");
            return "redirect:/usuarios/login";
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/usuarios/registro";
        }
    }
    
    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        model.addAttribute("titulo", "Iniciar Sesión - ShopCart");
        return "usuarios/login";
    }
    
    @PostMapping("/login")
    public String procesarLogin(@RequestParam String correo, 
                              @RequestParam String contrasena,
                              RedirectAttributes redirect) {
        Usuario usuario = usuarioService.validarLogin(correo, contrasena);
        if (usuario != null) {
            redirect.addFlashAttribute("exito", "Bienvenido " + usuario.getNombre());
            return "redirect:/";
        } else {
            redirect.addFlashAttribute("error", "Credenciales incorrectas");
            return "redirect:/usuarios/login";
        }
    }
}