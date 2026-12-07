package com.sazon.comunidad.controllers;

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

import com.sazon.comunidad.models.Valoracion;
import com.sazon.comunidad.services.ValoracionServicio;

@RestController
@RequestMapping("/api/valoraciones")
public class ValoracionControlador {

    @Autowired
    private ValoracionServicio servicio;

    
    @PostMapping
    public ResponseEntity<Valoracion> guardar(@RequestBody Valoracion datos) {
        Valoracion guardada = servicio.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    
    @GetMapping
    public ResponseEntity<List<Valoracion>> buscarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Valoracion> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Valoracion> modificar(@PathVariable UUID id, @RequestBody Valoracion datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    
    @GetMapping("/buscar/receta")
    public ResponseEntity<List<Valoracion>> buscarPorReceta(@RequestParam UUID idReceta) {
        return ResponseEntity.ok(servicio.buscarPorIdReceta(idReceta));
    }

    
    @GetMapping("/buscar/puntuacion")
    public ResponseEntity<List<Valoracion>> buscarPorPuntuacion(@RequestParam Integer puntuacion) {
        return ResponseEntity.ok(servicio.buscarPorPuntuacionMinima(puntuacion));
    }

    
    @GetMapping("/buscar/usuario")
    public ResponseEntity<List<Valoracion>> buscarPorUsuario(@RequestParam UUID idUsuario) {
        return ResponseEntity.ok(servicio.buscarPorIdUsuario(idUsuario));
    }
}