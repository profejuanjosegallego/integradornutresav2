package com.sazon.comunidad.controllers;

import com.sazon.comunidad.models.Colección;
import com.sazon.comunidad.services.ColecciónServicio;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/colecciones")
public class ColecciónControlador {

    @Autowired
    private ColecciónServicio colecciónServicio;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Colección guardar(@RequestBody Colección datos) {
        return colecciónServicio.guardar(datos);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Colección> buscarTodos() {
        return colecciónServicio.buscarTodos();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Colección buscarPorId(@PathVariable UUID id) {
        return colecciónServicio.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Colección modificar(@PathVariable UUID id, @RequestBody Colección datos) {
        return colecciónServicio.modificar(id, datos);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable UUID id) {
        colecciónServicio.eliminar(id);
    }

    @GetMapping("/buscar/usuario")
    @ResponseStatus(HttpStatus.OK)
    public List<Colección> buscarPorIdUsuario(@RequestParam UUID idUsuario) {
        return colecciónServicio.buscarPorIdUsuario(idUsuario);
    }

    @GetMapping("/buscar/publicas")
    @ResponseStatus(HttpStatus.OK)
    public List<Colección> buscarPorPúblicaTrue() {
        return colecciónServicio.buscarPorPúblicaTrue();
    }

    @GetMapping("/buscar/nombre")
    @ResponseStatus(HttpStatus.OK)
    public List<Colección> buscarPorNombre(@RequestParam String nombre) {
        return colecciónServicio.buscarPorNombreContainingIgnoreCase(nombre);
    }
}
