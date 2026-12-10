package com.sazon.nutricion.controllers;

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

import com.example.NutreAppBack2.models.nutricion.Alergeno;
import com.example.NutreAppBack2.models.nutricion.helpers.NivelRiesgo;
import com.sazon.nutricion.services.AlérgenoServicio;

@RestController
@RequestMapping("/api/alergenos")
public class AlérgenoControlador {

    private final AlérgenoServicio servicio;

    @Autowired
    public AlérgenoControlador(AlérgenoServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<Alergeno> crear(@RequestBody Alergeno datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(datos));
    }

    @GetMapping
    public ResponseEntity<List<Alergeno>> listar() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alergeno> buscarPorId(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alergeno> modificar(@PathVariable("id") UUID id, @RequestBody Alergeno datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<Alergeno>> buscarPorNombre(@RequestParam("nombre") String nombre) {
        return ResponseEntity.ok(servicio.buscarPorNombreContainingIgnoreCase(nombre));
    }

    @GetMapping("/buscar/nivel-riesgo")
    public ResponseEntity<List<Alergeno>> buscarPorNivelRiesgo(@RequestParam("nivelRiesgo") NivelRiesgo nivelRiesgo) {
        return ResponseEntity.ok(servicio.buscarPorNivelRiesgo(nivelRiesgo));
    }

    @GetMapping("/buscar/activo")
    public ResponseEntity<List<Alergeno>> buscarActivos() {
        return ResponseEntity.ok(servicio.buscarPorActivoTrue());
    }
}
