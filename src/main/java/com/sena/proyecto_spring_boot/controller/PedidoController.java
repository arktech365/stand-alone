package com.sena.proyecto.controller;

import com.sena.proyecto.model.Pedido;
import com.sena.proyecto.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    
    @Autowired
    private PedidoService pedidoService;
    
    @GetMapping
    public String listarPedidos(Model model) {
        Long idUsuario = 1L; // Usuario simulado
        List<Pedido> pedidos = pedidoService.obtenerPedidosPorUsuario(idUsuario);
        model.addAttribute("pedidos", pedidos);
        model.addAttribute("titulo", "Mis Pedidos");
        return "pedidos/lista";
    }
    
    @GetMapping("/{id}")
    public String verDetallePedido(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.obtenerPedidoPorId(id);
        if (pedido == null) {
            return "redirect:/pedidos";
        }
        model.addAttribute("pedido", pedido);
        model.addAttribute("titulo", "Pedido #" + pedido.getIdPedido());
        return "pedidos/detalle";
    }
    
    @PostMapping("/crear")
    public String crearPedido(RedirectAttributes redirect) {
        try {
            Long idUsuario = 1L;
            Pedido pedido = pedidoService.crearPedidoDesdeCarrito(idUsuario);
            redirect.addFlashAttribute("exito", "Pedido creado exitosamente. Número: " + pedido.getIdPedido());
            return "redirect:/pedidos/" + pedido.getIdPedido();
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al crear pedido: " + e.getMessage());
            return "redirect:/carrito";
        }
    }
}