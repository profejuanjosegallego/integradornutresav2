package com.sazon.nutricion.controllers;

import com.example.NutreAppBack2.models.nutricion.InformacionNutricional;
import com.sazon.nutricion.services.InformaciónNutricionalServicio;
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
@RequestMapping("/api/informacion-nutricional")
public class InformaciónNutricionalControlador {

    @Autowired
    private InformaciónNutricionalServicio servicio;

    @PostMapping
    public ResponseEntity<InformacionNutricional> guardar(
            @RequestParam(value = "idAlergeno", required = false) UUID idAlérgeno,
            @RequestBody InformacionNutricional datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(idAlérgeno, datos));
    }

    @GetMapping
    public ResponseEntity<List<InformacionNutricional>> buscarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InformacionNutricional> buscarPorId(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InformacionNutricional> modificar(@PathVariable("id") UUID id,
            @RequestBody InformacionNutricional datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/producto")
    public ResponseEntity<InformacionNutricional> buscarPorIdProducto(@RequestParam("idProducto") UUID idProducto) {
        return ResponseEntity.of(servicio.buscarPorIdProducto(idProducto));
    }

    @GetMapping("/buscar/calorias")
    public ResponseEntity<List<InformacionNutricional>> buscarPorCalorías(@RequestParam("calorias") Double calorías) {
        return ResponseEntity.ok(servicio.buscarPorCaloríasLessThanEqual(calorías));
    }

    @GetMapping("/buscar/proteinas-g")
    public ResponseEntity<List<InformacionNutricional>> buscarPorProteínas(@RequestParam("gramos") Double gramos) {
        return ResponseEntity.ok(servicio.buscarPorProteínasGGreaterThanEqual(gramos));
    }
}
