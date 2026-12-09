package com.sazon.catalogo.controllers;

import com.sazon.catalogo.models.Marca;
import com.sazon.catalogo.services.MarcaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/marcas")
public class MarcaControlador {

    @Autowired
    private MarcaServicio marcaServicio;

    @PostMapping
    public ResponseEntity<Marca> crear(@RequestBody Marca datos) {
        Marca nuevaMarca = marcaServicio.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMarca);
    }

    @GetMapping
    public ResponseEntity<List<Marca>> listarTodos() {
        return ResponseEntity.ok(marcaServicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marca> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(marcaServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Marca> modificar(@PathVariable UUID id, @RequestBody Marca datos) {
        return ResponseEntity.ok(marcaServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        marcaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/nombre")
    public ResponseEntity<Marca> buscarPorNombre(@RequestParam String nombre) {
        Marca marca = marcaServicio.buscarPorNombreIgnoreCase(nombre)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró una marca con el nombre: " + nombre
                ));
        return ResponseEntity.ok(marca);
    }

    @GetMapping("/buscar/pais-origen")
    public ResponseEntity<List<Marca>> buscarPorPaisOrigen(@RequestParam String paisOrigen) {
        return ResponseEntity.ok(marcaServicio.buscarPorPaisOrigen(paisOrigen));
    }

    @GetMapping("/buscar/activa")
    public ResponseEntity<List<Marca>> buscarActivas() {
        return ResponseEntity.ok(marcaServicio.buscarPorActivaTrueOrderByNombreAsc());
    }
}