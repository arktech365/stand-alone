package com.sena.proyecto_spring_boot.repository;

public package com.sena.proyecto.repository;

import com.sena.proyecto.model.Carrito;
import com.sena.proyecto.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    Optional<Carrito> findByUsuario(Usuario usuario);
    Optional<Carrito> findByUsuarioIdUsuario(Long idUsuario);
} {
    
}
