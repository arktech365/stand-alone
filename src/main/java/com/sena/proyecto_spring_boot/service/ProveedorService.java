package com.sena.proyecto.service;

import com.sena.proyecto.model.Proveedor;
import com.sena.proyecto.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProveedorService {
    
    @Autowired
    private ProveedorRepository proveedorRepository;
    
    public List<Proveedor> obtenerTodos() {
        return proveedorRepository.findAll();
    }
    
    public Proveedor guardar(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }
    
    public Proveedor obtenerPorId(Long id) {
        return proveedorRepository.findById(id).orElse(null);
    }
    
    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }
    
    public List<Proveedor> buscarPorEmpresa(String empresa) {
        return proveedorRepository.findByEmpresaContainingIgnoreCase(empresa);
    }
}