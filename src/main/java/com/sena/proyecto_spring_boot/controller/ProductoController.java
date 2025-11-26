package com.sena.proyecto.controller;

import com.sena.proyecto.model.Producto;
import com.sena.proyecto.model.Categoria;
import com.sena.proyecto.service.ProductoService;
import com.sena.proyecto.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private CategoriaService categoriaService;
    
    @GetMapping
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.obtenerDisponibles();
        model.addAttribute("productos", productos);
        model.addAttribute("titulo", "Catálogo de Productos");
        return "productos/lista";
    }
    
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtenerPorId(id);
        if (producto == null) {
            return "redirect:/productos";
        }
        model.addAttribute("producto", producto);
        model.addAttribute("titulo", producto.getNombre() + " - ShopCart");
        return "productos/detalle";
    }
    
    @GetMapping("/buscar")
    public String buscarProductos(@RequestParam String q, Model model) {
        List<Producto> productos = productoService.buscarPorNombre(q);
        model.addAttribute("productos", productos);
        model.addAttribute("terminoBusqueda", q);
        model.addAttribute("titulo", "Resultados para: " + q);
        return "productos/lista";
    }
    
    @GetMapping("/categoria/{idCategoria}")
    public String productosPorCategoria(@PathVariable Long idCategoria, Model model) {
        List<Producto> productos = productoService.obtenerPorCategoria(idCategoria);
        Categoria categoria = categoriaService.obtenerPorId(idCategoria);
        model.addAttribute("productos", productos);
        model.addAttribute("categoria", categoria);
        model.addAttribute("titulo", "Productos - " + (categoria != null ? categoria.getNombre() : "Categoría"));
        return "productos/lista";
    }
}