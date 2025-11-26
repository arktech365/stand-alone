package com.sena.proyecto.service;

import com.sena.proyecto.model.Categoria;
import com.sena.proyecto.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<Categoria> obtenerTodas() {
        return categoriaRepository.findAll();
    }
    
    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    
    public Categoria obtenerPorId(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }
    
    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}