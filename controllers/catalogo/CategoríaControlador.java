package controllers.catalogo;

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

import models.catalogo.Categoría;
import services.catalogo.CategoríaServicio;

@RestController
@RequestMapping("/api/categorias")
public class CategoríaControlador {

    @Autowired
    private CategoríaServicio servicio;

    // ---------- CRUD ----------

    // POST /api/categorias -> 201 Created
    @PostMapping
    public ResponseEntity<Categoría> crear(@RequestBody Categoría datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(datos));
    }

    // GET /api/categorias -> 200
    @GetMapping
    public ResponseEntity<List<Categoría>> listarTodas() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    // GET /api/categorias/{id} -> 200 (404 si no existe)
    @GetMapping("/{id}")
    public ResponseEntity<Categoría> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    // PUT /api/categorias/{id} -> 200
    @PutMapping("/{id}")
    public ResponseEntity<Categoría> modificar(@PathVariable UUID id, @RequestBody Categoría datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    // DELETE /api/categorias/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Las 3 consultas personalizadas ----------

    // GET /api/categorias/buscar/nombre?nombre=...
    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<Categoría>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(servicio.buscarPorNombreContainingIgnoreCase(nombre));
    }

    // GET /api/categorias/buscar/activa
    @GetMapping("/buscar/activa")
    public ResponseEntity<List<Categoría>> buscarActivas() {
        return ResponseEntity.ok(servicio.buscarPorActivaTrue());
    }

    // GET /api/categorias/buscar/usuario-creador?idUsuarioCreador=...
    @GetMapping("/buscar/usuario-creador")
    public ResponseEntity<List<Categoría>> buscarPorUsuarioCreador(@RequestParam UUID idUsuarioCreador) {
        return ResponseEntity.ok(servicio.buscarPorIdUsuarioCreador(idUsuarioCreador));
    }
}