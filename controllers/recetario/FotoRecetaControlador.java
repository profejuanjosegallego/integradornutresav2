package com.sazon.recetario.controllers;

import com.sazon.recetario.models.FotoReceta;
import com.sazon.recetario.services.FotoRecetaServicio;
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

@RestController
@RequestMapping("/api/fotos-receta")
public class FotoRecetaControlador {

    @Autowired
    private FotoRecetaServicio fotoRecetaServicio;

    @PostMapping
    public ResponseEntity<FotoReceta> crear(
            @RequestParam UUID idReceta,
            @RequestBody FotoReceta datos) {
        FotoReceta creada = fotoRecetaServicio.guardar(idReceta, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<FotoReceta>> listarTodos() {
        return ResponseEntity.ok(fotoRecetaServicio.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FotoReceta> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(fotoRecetaServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FotoReceta> modificar(
            @PathVariable UUID id,
            @RequestBody FotoReceta datos) {
        return ResponseEntity.ok(fotoRecetaServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        fotoRecetaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/receta")
    public ResponseEntity<List<FotoReceta>> buscarPorReceta(@RequestParam UUID idReceta) {
        return ResponseEntity.ok(fotoRecetaServicio.buscarPorRecetaId(idReceta));
    }

    @GetMapping("/buscar/receta-y-es-portada")
    public ResponseEntity<FotoReceta> buscarPortadaPorReceta(@RequestParam UUID idReceta) {
        return fotoRecetaServicio.buscarPortadaPorRecetaId(idReceta)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/descripcion")
    public ResponseEntity<List<FotoReceta>> buscarPorDescripcion(@RequestParam String texto) {
        return ResponseEntity.ok(fotoRecetaServicio.buscarPorDescripcion(texto));
    }
}