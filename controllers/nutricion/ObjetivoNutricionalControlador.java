package com.sazon.nutricion.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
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

import com.sazon.nutricion.models.ObjetivoNutricional;
import com.sazon.nutricion.services.ObjetivoNutricionalServicio;

@RestController
@RequestMapping("/api/objetivos-nutricionales")
public class ObjetivoNutricionalControlador {

    @Autowired
    private ObjetivoNutricionalServicio servicio;

    @PostMapping
    public ResponseEntity<ObjetivoNutricional> crear(@RequestParam("idPerfilAlimentario") UUID idPerfilAlimentario,
            @RequestBody ObjetivoNutricional datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(idPerfilAlimentario, datos));
    }

    @GetMapping
    public ResponseEntity<List<ObjetivoNutricional>> listar() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObjetivoNutricional> buscarPorId(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObjetivoNutricional> modificar(@PathVariable("id") UUID id,
            @RequestBody ObjetivoNutricional datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/perfil-alimentario")
    public ResponseEntity<List<ObjetivoNutricional>> buscarPorPerfilAlimentario(
            @RequestParam("idPerfilAlimentario") UUID idPerfilAlimentario) {
        return ResponseEntity.ok(servicio.buscarPorPerfilAlimentarioId(idPerfilAlimentario));
    }

    @GetMapping("/buscar/fecha-fin")
    public ResponseEntity<List<ObjetivoNutricional>> buscarPorFechaFin(
            @RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(servicio.buscarPorFechaFinAfter(fecha));
    }

    @GetMapping("/buscar/meta-calorias")
    public ResponseEntity<List<ObjetivoNutricional>> buscarPorMetaCalorías(
            @RequestParam("minimo") Integer mínimo, @RequestParam("maximo") Integer máximo) {
        return ResponseEntity.ok(servicio.buscarPorMetaCaloríasBetween(mínimo, máximo));
    }
}
