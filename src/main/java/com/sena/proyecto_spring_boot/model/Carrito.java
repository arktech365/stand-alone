package com.sena.proyecto.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carrito")
public class Carrito {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Carrito")
    private Long idCarrito;
    
    @ManyToOne
    @JoinColumn(name = "ID_Usuario", nullable = false)
    private Usuario usuario;
    
    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    @OneToMany(mappedBy = "carrito", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CarritoProducto> productos = new ArrayList<>();
    
    // Constructores
    public Carrito() {}
    
    public Carrito(Usuario usuario) {
        this.usuario = usuario;
    }
    
    // Getters y Setters
    public Long getIdCarrito() { return idCarrito; }
    public void setIdCarrito(Long idCarrito) { this.idCarrito = idCarrito; }
    
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    public List<CarritoProducto> getProductos() { return productos; }
    public void setProductos(List<CarritoProducto> productos) { this.productos = productos; }
    
    // Métodos de negocio
    public void agregarProducto(Producto producto, int cantidad) {
        CarritoProducto carritoProducto = new CarritoProducto(this, producto, cantidad);
        this.productos.add(carritoProducto);
    }
    
    public double calcularTotal() {
        return productos.stream()
                .mapToDouble(cp -> cp.getProducto().getPrecio().doubleValue() * cp.getCantidad())
                .sum();
    }
}