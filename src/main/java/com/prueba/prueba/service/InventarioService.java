package com.prueba.prueba.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prueba.prueba.inventario.Inventario;
import com.prueba.prueba.repository.InventarioRepository;

import jakarta.transaction.Transactional;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository InventarioRepository;

    public void createInventario(Inventario inventario){
        InventarioRepository.save(inventario);
    }

    public List<Inventario> verInventarios() {
        return InventarioRepository.findAll();
    }

    @Transactional
    public Inventario buscarInventarioId(Long id){
        return InventarioRepository.findById(id).orElse(null);
    }

    @Transactional
    public void eliminarInventario(Inventario inventario){
        InventarioRepository.delete(inventario);
    }

    @Transactional
    public Inventario actualizarInventario(Long id, Inventario inventario) {
        inventario.setId(id);                 // asegura que se actualiza el recurso {id}
        return InventarioRepository.save(inventario);
    }

}
