package com.sena.proyecto.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "proveedor")
public class Proveedor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Proveedor")
    private Long idProveedor;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "Nombre", nullable = false, length = 100)
    private String nombre;
    
    @NotBlank(message = "La empresa es obligatoria")
    @Column(name = "Empresa", nullable = false, length = 150)
    private String empresa;
    
    @Column(name = "Contacto", length = 100)
    private String contacto;
    
    @Column(name = "Telefono", length = 15)
    private String telefono;
    
    @Column(name = "Email", length = 150)
    private String email;
    
    // Constructores
    public Proveedor() {}
    
    public Proveedor(String nombre, String empresa, String contacto, String telefono, String email) {
        this.nombre = nombre;
        this.empresa = empresa;
        this.contacto = contacto;
        this.telefono = telefono;
        this.email = email;
    }
    
    // Getters y Setters
    public Long getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Long idProveedor) { this.idProveedor = idProveedor; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }
    
    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return empresa + " - " + nombre;
    }
}