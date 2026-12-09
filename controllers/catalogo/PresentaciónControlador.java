package com.sazon.catalogo.controllers;

import com.sazon.catalogo.models.Presentación;
import com.sazon.catalogo.models.enums.UnidadMedida; 
import com.sazon.catalogo.services.PresentaciónServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/presentaciones")
public class PresentaciónControlador {

    @Autowired
    private PresentaciónServicio presentacionServicio;

    @PostMapping
    public ResponseEntity<Presentación> guardar(
            @RequestParam UUID idProducto,
            @RequestBody Presentación datos) {
        Presentación creada = presentacionServicio.guardar(idProducto, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<Presentación>> buscarTodos() {
        List<Presentación> lista = presentacionServicio.buscarTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Presentación> buscarPorId(@PathVariable UUID id) {
        Presentación encontrada = presentacionServicio.buscarPorId(id);
        return ResponseEntity.ok(encontrada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Presentación> modificar(
            @PathVariable UUID id,
            @RequestBody Presentación datos) {
        Presentación actualizada = presentacionServicio.modificar(id, datos);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        presentacionServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    

    @GetMapping("/buscar/producto")
    public ResponseEntity<List<Presentación>> buscarPorProductoId(@RequestParam UUID idProducto) {
        List<Presentación> lista = presentacionServicio.buscarPorProductoId(idProducto);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/buscar/unidad-medida")
    public ResponseEntity<List<Presentación>> buscarPorUnidadMedida(@RequestParam UnidadMedida unidadMedida) {
        List<Presentación> lista = presentacionServicio.buscarPorUnidadMedida(unidadMedida);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/buscar/precio")
    public ResponseEntity<List<Presentación>> buscarPorPrecio(@RequestParam Double precio) {
        List<Presentación> lista = presentacionServicio.buscarPorPrecioLessThanEqualOrderByPrecioAsc(precio);
        return ResponseEntity.ok(lista);
    }
}