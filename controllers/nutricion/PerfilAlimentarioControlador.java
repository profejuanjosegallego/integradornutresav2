package com.sazon.nutricion.controllers;

import java.util.List;
import java.util.Optional;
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

import com.sazon.nutricion.models.PerfilAlimentario;
import com.sazon.nutricion.models.helpers.TipoDieta;
import com.sazon.nutricion.services.PerfilAlimentarioServicio;

@RestController
@RequestMapping("/api/perfiles-alimentarios")
public class PerfilAlimentarioControlador {

    @Autowired
    private PerfilAlimentarioServicio servicio;

    // POST -> 201 Created
    @PostMapping
    public ResponseEntity<PerfilAlimentario> guardar(@RequestBody PerfilAlimentario datos){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.servicio.guardar(datos));
    }

    // GET -> 200 (lista)
    @GetMapping
    public ResponseEntity<List<PerfilAlimentario>> buscarTodos(){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarTodos());
    }

    // GET /{id} -> 200 (el servicio lanza 404 si no existe)
    @GetMapping("/{id}")
    public ResponseEntity<PerfilAlimentario> buscarPorId(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarPorId(id));
    }

    // PUT /{id} -> 200
    @PutMapping("/{id}")
    public ResponseEntity<PerfilAlimentario> modificar(@PathVariable UUID id, @RequestBody PerfilAlimentario datos){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.modificar(id, datos));
    }

    // DELETE /{id} -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id){
        this.servicio.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // Consultas

    // GET /buscar/usuario?idUsuario=... -> 200
    @GetMapping("/buscar/usuario")
    public ResponseEntity<Optional<PerfilAlimentario>> buscarPorIdUsuario(@RequestParam UUID idUsuario){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarPorIdUsuario(idUsuario));
    }

    // GET /buscar/tipo-dieta?tipoDieta=... -> 200
    @GetMapping("/buscar/tipo-dieta")
    public ResponseEntity<List<PerfilAlimentario>> buscarPorTipoDieta(@RequestParam TipoDieta tipoDieta){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarPorTipoDieta(tipoDieta));
    }

    // GET /buscar/calorias-diarias?minimo=...&maximo=... -> 200
    @GetMapping("/buscar/calorias-diarias")
    public ResponseEntity<List<PerfilAlimentario>> buscarPorCaloriasDiariasBetween(@RequestParam Integer minimo, @RequestParam Integer maximo){
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarPorCaloriasDiariasBetween(minimo, maximo));
    }

}
