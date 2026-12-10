package com.sazon.nutricion.controllers;

import com.sazon.nutricion.models.RestriccionPerfil;
import com.sazon.nutricion.models.helpers.TipoRestriccion;
import com.sazon.nutricion.services.RestriccionPerfilServicio;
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

@RestController
@RequestMapping("/api/restricciones-perfil")
public class RestriccionPerfilControlador {

    @Autowired
    private RestriccionPerfilServicio servicio;

    @PostMapping
    public ResponseEntity<RestriccionPerfil> guardar(@RequestParam UUID idPerfilAlimentario,
            @RequestParam UUID idAlergeno, @RequestBody RestriccionPerfil datos) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(servicio.guardar(idPerfilAlimentario, idAlergeno, datos));
    }

    @GetMapping
    public ResponseEntity<List<RestriccionPerfil>> buscarTodos() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestriccionPerfil> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestriccionPerfil> modificar(@PathVariable UUID id,
            @RequestBody RestriccionPerfil datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/buscar/perfil-alimentario")
    public ResponseEntity<List<RestriccionPerfil>> buscarPorPerfilAlimentario(
            @RequestParam UUID idPerfilAlimentario) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(servicio.buscarPorPerfilAlimentarioId(idPerfilAlimentario));
    }

    @GetMapping("/buscar/alergeno")
    public ResponseEntity<List<RestriccionPerfil>> buscarPorAlergeno(@RequestParam UUID idAlergeno) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarPorAlergenoId(idAlergeno));
    }

    @GetMapping("/buscar/tipo")
    public ResponseEntity<List<RestriccionPerfil>> buscarPorTipo(@RequestParam TipoRestriccion tipo) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarPorTipo(tipo));
    }
}
