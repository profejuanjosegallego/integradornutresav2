package com.example.NutreAppBack2.controllers.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import com.example.NutreAppBack2.services.recetario.CategoriaRecetaServicio;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categorias-receta")
public class CategoriaRecetaControlador {

    @Autowired
    private CategoriaRecetaServicio servicio;

    @PostMapping
    public ResponseEntity<CategoriaReceta> guardar(@RequestBody CategoriaReceta datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(datos));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaReceta>> buscarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaReceta> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaReceta> modificar(@PathVariable UUID id, @RequestBody CategoriaReceta datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<CategoriaReceta>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(servicio.buscarPorNombreContainingIgnoreCase(nombre));
    }

    @GetMapping("/buscar/activa")
    public ResponseEntity<List<CategoriaReceta>> buscarActivas() {
        return ResponseEntity.ok(servicio.buscarPorActivaTrue());
    }

    @GetMapping("/buscar/usuario-creador")
    public ResponseEntity<List<CategoriaReceta>> buscarPorUsuarioCreador(@RequestParam UUID idUsuarioCreador) {
        return ResponseEntity.ok(servicio.buscarPorIdUsuarioCreador(idUsuarioCreador));
    }

}
