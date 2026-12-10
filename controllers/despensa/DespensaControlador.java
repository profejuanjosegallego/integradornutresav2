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

import com.sazon.despensa.services.DespensaServicio;

import models.despensa.Despensa;

@RestController
@RequestMapping("/api/despensas")
public class DespensaControlador {

    @Autowired
    private DespensaServicio servicio;

    @PostMapping
    public ResponseEntity<Despensa> guardar(@RequestBody Despensa datos) {
        Despensa nuevaDespensa = servicio.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaDespensa);
    }

    @GetMapping
    public ResponseEntity<List<Despensa>> buscarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despensa> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Despensa> modificar(@PathVariable UUID id, @RequestBody Despensa datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/usuario")
    public ResponseEntity<List<Despensa>> buscarPorUsuario(@RequestParam UUID idUsuario) {
        return ResponseEntity.ok(servicio.buscarPorIdUsuario(idUsuario));
    }

    @GetMapping("/buscar/usuario-y-activa")
    public ResponseEntity<List<Despensa>> buscarPorUsuarioYActiva(@RequestParam UUID idUsuario) {
        return ResponseEntity.ok(servicio.buscarPorIdUsuarioAndActivaTrue(idUsuario));
    }

    @GetMapping("/buscar/fecha-creacion")
    public ResponseEntity<List<Despensa>> buscarPorFechaCreacion(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(servicio.buscarPorFechaCreaciónBetween(desde, hasta));
    }

}