package com.sena.proyecto.repository;

import com.sena.proyecto.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    List<Proveedor> findByEmpresaContainingIgnoreCase(String empresa);
    List<Proveedor> findByNombreContainingIgnoreCase(String nombre);
}