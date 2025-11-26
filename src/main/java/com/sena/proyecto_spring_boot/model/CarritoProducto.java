package com.sena.proyecto.model;

import javax.persistence.*;

@Entity
@Table(name = "carrito_producto")
public class CarritoProducto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Carrito_Producto")
    private Long idCarritoProducto;
    
    @ManyToOne
    @JoinColumn(name = "ID_Carrito", nullable = false)
    private Carrito carrito;
    
    @ManyToOne
    @JoinColumn(name = "ID_Producto", nullable = false)
    private Producto producto;
    
    @Column(name = "Cantidad", nullable = false)
    private Integer cantidad = 1;
    
    // Constructores
    public CarritoProducto() {}
    
    public CarritoProducto(Carrito carrito, Producto producto, Integer cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
    }
    
    // Getters y Setters
    public Long getIdCarritoProducto() { return idCarritoProducto; }
    public void setIdCarritoProducto(Long idCarritoProducto) { this.idCarritoProducto = idCarritoProducto; }
    
    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }
    
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    
    // Método para calcular subtotal
    public double getSubtotal() {
        return producto.getPrecio().doubleValue() * cantidad;
    }
}