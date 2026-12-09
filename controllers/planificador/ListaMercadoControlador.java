package com.sazon.planificador.controllers;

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

import com.sazon.planificador.models.ListaMercado;
import com.sazon.planificador.services.ListaMercadoServicio;

@RestController
@RequestMapping("/api/listas-mercado")
public class ListaMercadoControlador {

    @Autowired
    private ListaMercadoServicio listaMercadoServicio;

    @PostMapping("/{idPlanSemanal}")
    public ResponseEntity<ListaMercado> guardar(
            @PathVariable UUID idPlanSemanal,
            @RequestBody ListaMercado datos) {
        ListaMercado creada = listaMercadoServicio.guardar(idPlanSemanal, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<ListaMercado>> listarTodos() {
        return ResponseEntity.ok(listaMercadoServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListaMercado> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(listaMercadoServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ListaMercado> modificar(
            @PathVariable UUID id,
            @RequestBody ListaMercado datos) {
        return ResponseEntity.ok(listaMercadoServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        listaMercadoServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/plan-semanal")
    public ResponseEntity<List<ListaMercado>> buscarPorPlanSemanal(
            @RequestParam UUID idPlanSemanal) {
        return ResponseEntity.ok(listaMercadoServicio.buscarPorPlanSemanal(idPlanSemanal));
    }

    @GetMapping("/buscar/pendientes")
    public ResponseEntity<List<ListaMercado>> buscarPendientes() {
        return ResponseEntity.ok(listaMercadoServicio.buscarPendientes());
    }

    @GetMapping("/buscar/presupuesto")
    public ResponseEntity<List<ListaMercado>> buscarPorPresupuestoMaximo(
            @RequestParam Double presupuestoMaximo) {
        return ResponseEntity.ok(listaMercadoServicio.buscarPorPresupuestoMaximo(presupuestoMaximo));
    }

}
