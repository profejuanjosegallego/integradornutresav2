package com.sazon.despensa.controllers;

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

import com.sazon.despensa.modelo.HistorialConsumo;
import com.sazon.despensa.services.HistorialConsumoServicio;

@RestController
@RequestMapping("/api/historial-consumo")
public class HistorialConsumoControlador {

    @Autowired
    private HistorialConsumoServicio servicio;

    // ---------- CRUD ----------

    @PostMapping
    public ResponseEntity<HistorialConsumo> crear(
            @RequestParam("idItemDespensa") UUID idItemDespensa,
            @RequestBody HistorialConsumo datos) {
        HistorialConsumo creado = servicio.guardar(idItemDespensa, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<HistorialConsumo>> listarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialConsumo> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialConsumo> modificar(
            @PathVariable UUID id,
            @RequestBody HistorialConsumo datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Consultas personalizadas ----------

    @GetMapping("/buscar/item-despensa")
    public ResponseEntity<List<HistorialConsumo>> buscarPorItemDespensa(
            @RequestParam("idItemDespensa") UUID idItemDespensa) {
        return ResponseEntity.ok(servicio.buscarPorÍtemDespensaId(idItemDespensa));
    }

    @GetMapping("/buscar/fecha-consumo")
    public ResponseEntity<List<HistorialConsumo>> buscarPorFechaConsumo(
            @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam("hasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(servicio.buscarPorFechaConsumoBetween(desde, hasta));
    }

    @GetMapping("/buscar/cantidad-consumida")
    public ResponseEntity<List<HistorialConsumo>> buscarPorCantidadConsumida(
            @RequestParam("cantidad") Double cantidad) {
        return ResponseEntity.ok(servicio.buscarPorCantidadConsumidaGreaterThan(cantidad));
    }
}
