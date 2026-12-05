package com.sazon.planificador.controllers;

import com.sazon.planificador.entities.PlanSemanal;
import com.sazon.planificador.services.PlanSemanalServicio;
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

@RestController
@RequestMapping("/api/planes-semanales")
public class PlanSemanalControlador {

    @Autowired
    private PlanSemanalServicio servicio;

    @PostMapping
    public ResponseEntity<PlanSemanal> crear(@RequestBody PlanSemanal datos) {
        PlanSemanal creado = this.servicio.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<PlanSemanal>> listarTodos() {
        return ResponseEntity.ok(this.servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanSemanal> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(this.servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanSemanal> modificar(@PathVariable UUID id, @RequestBody PlanSemanal datos) {
        return ResponseEntity.ok(this.servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        this.servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/usuario")
    public ResponseEntity<List<PlanSemanal>> buscarPorUsuario(@RequestParam UUID idUsuario) {
        return ResponseEntity.ok(this.servicio.buscarPorIdUsuario(idUsuario));
    }

    @GetMapping("/buscar/usuario-y-activo")
    public ResponseEntity<PlanSemanal> buscarActivoPorUsuario(@RequestParam UUID idUsuario) {
        return ResponseEntity.ok(this.servicio.buscarPorIdUsuarioAndActivoTrue(idUsuario));
    }

    @GetMapping("/buscar/fecha-inicio")
    public ResponseEntity<List<PlanSemanal>> buscarPorFechaInicio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(this.servicio.buscarPorFechaInicioBetween(desde, hasta));
    }
}