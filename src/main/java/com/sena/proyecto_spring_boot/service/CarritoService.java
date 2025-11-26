package com.sena.proyecto.service;

import com.sena.proyecto.model.*;
import com.sena.proyecto.repository.CarritoRepository;
import com.sena.proyecto.repository.CarritoProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class CarritoService {
    
    @Autowired
    private CarritoRepository carritoRepository;
    
    @Autowired
    private CarritoProductoRepository carritoProductoRepository;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private ProductoService productoService;
    
    public Carrito obtenerCarritoPorUsuario(Long idUsuario) {
        Optional<Carrito> carrito = carritoRepository.findByUsuarioIdUsuario(idUsuario);
        return carrito.orElseGet(() -> crearNuevoCarrito(idUsuario));
    }
    
    private Carrito crearNuevoCarrito(Long idUsuario) {
        Usuario usuario = usuarioService.obtenerPorId(idUsuario);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }
        Carrito carrito = new Carrito(usuario);
        return carritoRepository.save(carrito);
    }
    
    public void agregarProducto(Long idUsuario, Long idProducto, Integer cantidad) {
        Carrito carrito = obtenerCarritoPorUsuario(idUsuario);
        Producto producto = productoService.obtenerPorId(idProducto);
        
        if (producto == null || !producto.estaDisponible()) {
            throw new RuntimeException("Producto no disponible");
        }
        
        // Buscar si el producto ya está en el carrito
        Optional<CarritoProducto> existingItem = carrito.getProductos().stream()
                .filter(cp -> cp.getProducto().getIdProducto().equals(idProducto))
                .findFirst();
        
        if (existingItem.isPresent()) {
            // Actualizar cantidad
            CarritoProducto item = existingItem.get();
            item.setCantidad(item.getCantidad() + cantidad);
            carritoProductoRepository.save(item);
        } else {
            // Agregar nuevo producto
            CarritoProducto nuevoItem = new CarritoProducto(carrito, producto, cantidad);
            carritoProductoRepository.save(nuevoItem);
        }
    }
    
    public void eliminarProducto(Long idUsuario, Long idProducto) {
        Carrito carrito = obtenerCarritoPorUsuario(idUsuario);
        carrito.getProductos().removeIf(cp -> cp.getProducto().getIdProducto().equals(idProducto));
        carritoRepository.save(carrito);
    }
    
    public void actualizarCantidad(Long idUsuario, Long idProducto, Integer cantidad) {
        if (cantidad <= 0) {
            eliminarProducto(idUsuario, idProducto);
            return;
        }
        
        Carrito carrito = obtenerCarritoPorUsuario(idUsuario);
        carrito.getProductos().stream()
                .filter(cp -> cp.getProducto().getIdProducto().equals(idProducto))
                .findFirst()
                .ifPresent(cp -> {
                    cp.setCantidad(cantidad);
                    carritoProductoRepository.save(cp);
                });
    }
    
    public void vaciarCarrito(Long idUsuario) {
        Carrito carrito = obtenerCarritoPorUsuario(idUsuario);
        carrito.getProductos().clear();
        carritoRepository.save(carrito);
    }
}