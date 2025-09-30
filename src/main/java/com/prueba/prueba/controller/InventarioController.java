package com.prueba.prueba.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.prueba.inventario.Inventario;
import com.prueba.prueba.service.InventarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1/aprendiz")
// @CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin
public class InventarioController {
    @Autowired
    private InventarioService personaService;

    @PostMapping()
    public void createInventario(@RequestBody Inventario inventario) {
        personaService.createInventario(inventario);
    }

    @GetMapping()
    public List<Inventario> verInventario() {
        return personaService.verInventarios();
    }    

    @GetMapping("/{id}")
    public Inventario buscarInventarioId(@PathVariable Long id){
        return personaService.buscarInventarioId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarInventario(@PathVariable Long id){
        Inventario inventario = personaService.buscarInventarioId(id);
        if (inventario != null) personaService.eliminarInventario(inventario);
    }

    @PutMapping("/{id}")
    public Inventario actualizar(@PathVariable Long id, @RequestBody Inventario inventario) {
        return personaService.actualizarInventario(id, inventario);
    }
}
