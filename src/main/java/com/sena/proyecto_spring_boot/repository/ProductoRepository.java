package com.sena.proyecto.repository;

import com.sena.proyecto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
    List<Producto> findByCategoriaIdCategoria(Long idCategoria);
    List<Producto> findByStockGreaterThan(Integer stock);
}