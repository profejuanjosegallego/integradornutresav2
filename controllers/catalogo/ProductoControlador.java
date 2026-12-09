package com.sazon.catalogo.controllers;

import com.sazon.catalogo.models.Producto;
import com.sazon.catalogo.services.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {

    @Autowired
    private ProductoServicio productoServicio;

    // 1. POST /api/productos?idCategoria=...&idMarca=... -> 201 Created
    @PostMapping
    public ResponseEntity<Producto> guardar(
            @RequestParam UUID idCategoria,
            @RequestParam UUID idMarca,
            @RequestBody Producto datos) {
        Producto nuevoProducto = productoServicio.guardar(idCategoria, idMarca, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    // 2. GET /api/productos -> 200 OK
    @GetMapping
    public ResponseEntity<List<Producto>> buscarTodos() {
        return ResponseEntity.ok(productoServicio.buscarTodos());
    }

    // 3. GET /api/productos/{id} -> 200 OK (o 404 lanzado por el servicio)
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(productoServicio.buscarPorId(id));
    }

    // 4. PUT /api/productos/{id} -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<Producto> modificar(
            @PathVariable UUID id,
            @RequestBody Producto datos) {
        return ResponseEntity.ok(productoServicio.modificar(id, datos));
    }

    // 5. DELETE /api/productos/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        productoServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // 6. GET /api/productos/buscar/nombre?nombre=... -> 200 OK
    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoServicio.buscarPorNombreContainingIgnoreCase(nombre));
    }

    // 7. GET /api/productos/buscar/precio-referencia?minimo=...&maximo=... -> 200 OK
    @GetMapping("/buscar/precio-referencia")
    public ResponseEntity<List<Producto>> buscarPorPrecioReferencia(
            @RequestParam Double minimo,
            @RequestParam Double maximo) {
        return ResponseEntity.ok(productoServicio.buscarPorPrecioReferenciaBetween(minimo, maximo));
    }

    // 8. GET /api/productos/buscar/marca-y-activo?idMarca=... -> 200 OK
    @GetMapping("/buscar/marca-y-activo")
    public ResponseEntity<List<Producto>> buscarPorMarcaYActivo(@RequestParam UUID idMarca) {
        return ResponseEntity.ok(productoServicio.buscarPorMarcaIdAndActivoTrue(idMarca));
    }
}