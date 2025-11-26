package com.sena.proyecto.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Usuario")
    private Long idUsuario;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "Nombre", nullable = false, length = 100)
    private String nombre;
    
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Formato de correo inválido")
    @Column(name = "Correo", nullable = false, unique = true, length = 150)
    private String correo;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Column(name = "Contrasena", nullable = false, length = 255)
    private String contrasena;
    
    @Column(name = "Direccion", columnDefinition = "TEXT")
    private String direccion;
    
    @Column(name = "Telefono", length = 15)
    private String telefono;
    
    @Column(name = "Fecha_Registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();
    
    // Constructores
    public Usuario() {}
    
    public Usuario(String nombre, String correo, String contrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
    }
    
    // Getters y Setters
    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}