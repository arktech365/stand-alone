package com.sena.proyecto.service;

import com.sena.proyecto.model.*;
import com.sena.proyecto.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class PedidoService {
    
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private CarritoService carritoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private ProductoService productoService;
    
    public Pedido crearPedidoDesdeCarrito(Long idUsuario) {
        Carrito carrito = carritoService.obtenerCarritoPorUsuario(idUsuario);
        
        if (carrito.getProductos().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }
        
        // Calcular total
        BigDecimal total = BigDecimal.valueOf(carrito.calcularTotal());
        
        // Crear pedido
        Pedido pedido = new Pedido(carrito.getUsuario(), total);
        
        // Agregar detalles
        for (CarritoProducto item : carrito.getProductos()) {
            // Verificar stock
            Producto producto = item.getProducto();
            if (!producto.hayStockSuficiente(item.getCantidad())) {
                throw new RuntimeException("Stock insuficiente para: " + producto.getNombre());
            }
            
            // Reducir stock
            producto.setStock(producto.getStock() - item.getCantidad());
            productoService.guardar(producto);
            
            // Agregar detalle
            pedido.agregarDetalle(producto, item.getCantidad());
        }
        
        // Guardar pedido y vaciar carrito
        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        carritoService.vaciarCarrito(idUsuario);
        
        return pedidoGuardado;
    }
    
    public List<Pedido> obtenerPedidosPorUsuario(Long idUsuario) {
        return pedidoRepository.findByUsuarioIdUsuarioOrderByFechaPedidoDesc(idUsuario);
    }
    
    public List<Pedido> obtenerTodosLosPedidos() {
        return pedidoRepository.findAll();
    }
    
    public Pedido obtenerPedidoPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }
    
    public Pedido actualizarEstado(Long idPedido, Pedido.EstadoPedido nuevoEstado) {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        if (pedido != null) {
            pedido.setEstado(nuevoEstado);
            return pedidoRepository.save(pedido);
        }
        return null;
    }
}