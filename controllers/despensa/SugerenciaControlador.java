package com.sazon.despensa.controllers;

import com.sazon.despensa.models.Sugerencia;
import com.sazon.despensa.services.SugerenciaServicio;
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
@RequestMapping("/api/sugerencias")
public class SugerenciaControlador {

    @Autowired
    private SugerenciaServicio sugerenciaServicio;

    @PostMapping
    public ResponseEntity<Sugerencia> guardar(
            @RequestParam UUID idDespensa,
            @RequestBody Sugerencia datos) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sugerenciaServicio.guardar(idDespensa, datos));
    }

    @GetMapping
    public ResponseEntity<List<Sugerencia>> buscarTodos() {
        return ResponseEntity.ok(sugerenciaServicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sugerencia> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(sugerenciaServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sugerencia> modificar(
            @PathVariable UUID id,
            @RequestBody Sugerencia datos) {
        return ResponseEntity.ok(sugerenciaServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        sugerenciaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/despensa")
    public ResponseEntity<List<Sugerencia>> buscarPorDespensa(
            @RequestParam UUID idDespensa) {
        return ResponseEntity.ok(
                sugerenciaServicio.buscarPorDespensaIdOrderByPorcentajeCoincidenciaDesc(idDespensa));
    }

    @GetMapping("/buscar/aceptada")
    public ResponseEntity<List<Sugerencia>> buscarAceptadas() {
        return ResponseEntity.ok(sugerenciaServicio.buscarPorAceptadaTrue());
    }

    @GetMapping("/buscar/porcentaje-coincidencia")
    public ResponseEntity<List<Sugerencia>> buscarPorPorcentajeCoincidencia(
            @RequestParam Double porcentaje) {
        return ResponseEntity.ok(
                sugerenciaServicio.buscarPorPorcentajeCoincidenciaGreaterThanEqual(porcentaje));
    }
}
