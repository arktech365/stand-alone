package com.sena.proyecto.controller;

import com.sena.proyecto.model.Carrito;
import com.sena.proyecto.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carrito")
public class CarritoController {
    
    @Autowired
    private CarritoService carritoService;
    
    @GetMapping
    public String verCarrito(Model model) {
        // Simulamos un usuario con ID 1 (en producción sería el usuario autenticado)
        Long idUsuario = 1L;
        Carrito carrito = carritoService.obtenerCarritoPorUsuario(idUsuario);
        model.addAttribute("carrito", carrito);
        model.addAttribute("titulo", "Mi Carrito de Compras");
        return "carrito/ver";
    }
    
    @PostMapping("/agregar")
    public String agregarProducto(@RequestParam Long idProducto,
                                @RequestParam(defaultValue = "1") Integer cantidad,
                                RedirectAttributes redirect) {
        try {
            Long idUsuario = 1L; // Usuario simulado
            carritoService.agregarProducto(idUsuario, idProducto, cantidad);
            redirect.addFlashAttribute("exito", "Producto agregado al carrito");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al agregar producto: " + e.getMessage());
        }
        return "redirect:/productos";
    }
    
    @PostMapping("/actualizar")
    public String actualizarCantidad(@RequestParam Long idProducto,
                                   @RequestParam Integer cantidad,
                                   RedirectAttributes redirect) {
        try {
            Long idUsuario = 1L;
            carritoService.actualizarCantidad(idUsuario, idProducto, cantidad);
            redirect.addFlashAttribute("exito", "Carrito actualizado");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al actualizar carrito");
        }
        return "redirect:/carrito";
    }
    
    @PostMapping("/eliminar")
    public String eliminarProducto(@RequestParam Long idProducto,
                                 RedirectAttributes redirect) {
        try {
            Long idUsuario = 1L;
            carritoService.eliminarProducto(idUsuario, idProducto);
            redirect.addFlashAttribute("exito", "Producto eliminado del carrito");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al eliminar producto");
        }
        return "redirect:/carrito";
    }
    
    @PostMapping("/vaciar")
    public String vaciarCarrito(RedirectAttributes redirect) {
        try {
            Long idUsuario = 1L;
            carritoService.vaciarCarrito(idUsuario);
            redirect.addFlashAttribute("exito", "Carrito vaciado");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al vaciar carrito");
        }
        return "redirect:/carrito";
    }
}