package com.sazon.despensa.controllers;

import java.time.LocalDate;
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

import models.despensa.ItemDespensa;
import services.despensa.ItemDespensaServicio;

@RestController
@RequestMapping("/api/items-despensa")
public class ItemDespensaControlador {

    @Autowired
    private ItemDespensaServicio itemDespensaServicio;

    @PostMapping
    public ResponseEntity<ItemDespensa> guardar(
            @RequestParam UUID idDespensa,
            @RequestBody ItemDespensa datos) {
        ItemDespensa itemCreado = itemDespensaServicio.guardar(idDespensa, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemCreado);
    }

    @GetMapping
    public ResponseEntity<List<ItemDespensa>> buscarTodos() {
        List<ItemDespensa> items = itemDespensaServicio.buscarTodos();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDespensa> buscarPorId(@PathVariable UUID id) {
        ItemDespensa item = itemDespensaServicio.buscarPorId(id);
        return ResponseEntity.ok(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemDespensa> modificar(
            @PathVariable UUID id,
            @RequestBody ItemDespensa datos) {
        ItemDespensa itemActualizado = itemDespensaServicio.modificar(id, datos);
        return ResponseEntity.ok(itemActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        itemDespensaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/despensa")
    public ResponseEntity<List<ItemDespensa>> buscarPorDespensaId(@RequestParam UUID idDespensa) {
        List<ItemDespensa> items = itemDespensaServicio.buscarPorDespensaId(idDespensa);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/buscar/fecha-vencimiento")
    public ResponseEntity<List<ItemDespensa>> buscarPorFechaVencimientoBefore(@RequestParam LocalDate fecha) {
        List<ItemDespensa> items = itemDespensaServicio.buscarPorFechaVencimientoBefore(fecha);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/buscar/producto")
    public ResponseEntity<List<ItemDespensa>> buscarPorIdProducto(@RequestParam UUID idProducto) {
        List<ItemDespensa> items = itemDespensaServicio.buscarPorIdProducto(idProducto);
        return ResponseEntity.ok(items);
    }

}