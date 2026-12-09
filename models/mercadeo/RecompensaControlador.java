package com.sazon.mercadeo.controllers;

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
import com.sazon.mercadeo.models.Recompensa;
import com.sazon.mercadeo.services.RecompensaServicio;

@RestController
@RequestMapping("/api/recompensas")
public class RecompensaControlador {

    @Autowired
    private RecompensaServicio recompensaServicio;

    @PostMapping
    public ResponseEntity<Recompensa> guardar(@RequestParam UUID idCampana, @RequestBody Recompensa datos) {
        return new ResponseEntity<>(recompensaServicio.guardar(idCampana, datos), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Recompensa>> listar() {
        return new ResponseEntity<>(recompensaServicio.buscarPorStockGreaterThan(-1), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recompensa> buscarPorId(@PathVariable UUID id) {
        return new ResponseEntity<>(recompensaServicio.buscarPorId(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recompensa> modificar(@PathVariable UUID id, @RequestBody Recompensa datos) {
        return new ResponseEntity<>(recompensaServicio.modificar(id, datos), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        recompensaServicio.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/buscar/campana")
    public ResponseEntity<List<Recompensa>> buscarPorCampanaId(@RequestParam UUID idCampana) {
        return new ResponseEntity<>(recompensaServicio.buscarPorCampanaId(idCampana), HttpStatus.OK);
    }

    @GetMapping("/buscar/stock")
    public ResponseEntity<List<Recompensa>> buscarPorStock(@RequestParam Integer stock) {
        return new ResponseEntity<>(recompensaServicio.buscarPorStockGreaterThan(stock), HttpStatus.OK);
    }

    @GetMapping("/buscar/puntos-requeridos")
    public ResponseEntity<List<Recompensa>> buscarPorPuntos(@RequestParam Integer puntos) {
        return new ResponseEntity<>(recompensaServicio.buscarPorPuntosRequeridosLessThanEqual(puntos), HttpStatus.OK);
    }
}