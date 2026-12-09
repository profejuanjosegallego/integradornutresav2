package com.sazon.recetario.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sazon.recetario.model.Receta;
import com.sazon.recetario.services.RecetaServicio;

@RestController
@RequestMapping("/api/recetas")
public class RecetaControlador {

    @Autowired
    private RecetaServicio recetaServicio;

    
    @PostMapping
    public ResponseEntity<Receta> crear(
            @RequestParam UUID idCategoriaReceta,
            @RequestBody Receta datos) {
        Receta recetaCreada = recetaServicio.guardar(idCategoriaReceta, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(recetaCreada);
    }

    
    @GetMapping
    public ResponseEntity<List<Receta>> listarTodos() {
        return ResponseEntity.ok(recetaServicio.buscarTodos());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Receta> obtenerPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(recetaServicio.buscarPorId(id));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Receta> modificar(
            @PathVariable UUID id,
            @RequestBody Receta datos) {
        return ResponseEntity.ok(recetaServicio.modificar(id, datos));
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        recetaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    
    @GetMapping("/buscar/titulo")
    public ResponseEntity<List<Receta>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(recetaServicio.buscarPorTituloContainingIgnoreCase(titulo));
    }

    
    @GetMapping("/buscar/tiempo-preparacion-min")
    public ResponseEntity<List<Receta>> buscarPorTiempoPreparacionMin(@RequestParam Integer minutos) {
        return ResponseEntity.ok(recetaServicio.buscarPorTiempoPreparacionMinLessThanEqual(minutos));
    }

    
    public ResponseEntity<List<Receta>> buscarPorCategoriaReceta(@RequestParam UUID idCategoriaReceta) {
        return ResponseEntity.ok(recetaServicio.buscarPorCategoriaRecetaId(idCategoriaReceta));
    }
}