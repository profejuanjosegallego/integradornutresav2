
package com.example.NutreAppBack2.controllers.comunidad;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.NutreAppBack2.models.comunidad.Favorito;
import com.example.NutreAppBack2.services.comunidad.FavoritoServicio;

@RestController
@RequestMapping("/api/favoritos")
public class FavoritoControlador {

    @Autowired
    private FavoritoServicio favoritoServicio;

    @PostMapping
    public ResponseEntity<Favorito> guardar(
            @RequestParam(required = false) UUID idColeccion,
            @RequestBody Favorito datos) {

        Favorito favorito = favoritoServicio.guardar(idColeccion, datos);

        return ResponseEntity.status(HttpStatus.CREATED).body(favorito);
    }

    @GetMapping
    public ResponseEntity<List<Favorito>> buscarTodos() {
        return ResponseEntity.ok(favoritoServicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Favorito> buscarPorId(
            @PathVariable UUID id) {

        return ResponseEntity.ok(favoritoServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Favorito> modificar(
            @PathVariable UUID id,
            @RequestBody Favorito datos) {

        return ResponseEntity.ok(favoritoServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable UUID id) {

        favoritoServicio.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/usuario")
    public ResponseEntity<List<Favorito>> buscarPorUsuario(
            @RequestParam UUID idUsuario) {

        return ResponseEntity.ok(
            favoritoServicio.buscarPorIdUsuario(idUsuario)
        );
    }

    @GetMapping("/buscar/coleccion")
    public ResponseEntity<List<Favorito>> buscarPorColeccion(
            @RequestParam UUID idColeccion) {

        return ResponseEntity.ok(
            favoritoServicio.buscarPorColecciónId(idColeccion)
        );
    }

    @GetMapping("/buscar/usuario-y-receta")
    public ResponseEntity<Optional<Favorito>> buscarPorUsuarioYReceta(
            @RequestParam UUID idUsuario,
            @RequestParam UUID idReceta) {

        return ResponseEntity.ok(
            favoritoServicio.buscarPorIdUsuarioAndIdReceta(
                idUsuario, idReceta
            )
        );
    }
}
