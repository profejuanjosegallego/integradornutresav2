package com.sazon.nutricion.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.nutricion.Alergeno;
import com.example.NutreAppBack2.models.nutricion.helpers.NivelRiesgo;
import com.sazon.nutricion.repositories.IAlérgenoRepositorio;
import com.sazon.nutricion.validations.AlérgenoValidacion;

@Service
public class AlérgenoServicio {

    private final IAlérgenoRepositorio repositorio;
    private final AlérgenoValidacion validacion;

    @Autowired
    public AlérgenoServicio(IAlérgenoRepositorio repositorio, AlérgenoValidacion validacion) {
        this.repositorio = repositorio;
        this.validacion = validacion;
    }

    @Transactional
    public Alergeno guardar(Alergeno datos) {
        validacion.validarNombre(datos.getNombre());
        validacion.validarDescripción(datos.getDescripcion());
        validacion.validarNombreNoRepetido(datos.getNombre());
        Alergeno nuevo = new Alergeno(null, datos.getNombre(), datos.getDescripcion(),
                datos.getNivelRiesgo(), datos.getActivo(), datos.getIdUsuarioCreador());
        return repositorio.save(nuevo);
    }

    public Alergeno buscarPorId(UUID id) {
        return repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe un alérgeno con el id " + id));
    }

    public List<Alergeno> buscarTodos() {
        return repositorio.findAll();
    }

    @Transactional
    public Alergeno modificar(UUID id, Alergeno datos) {
        Alergeno existente = buscarPorId(id);
        String nombre = datos.getNombre();
        validacion.validarNombre(nombre);
        validacion.validarDescripción(datos.getDescripcion());
        if (!nombre.equalsIgnoreCase(existente.getNombre())) {
            validacion.validarNombreNoRepetido(nombre);
        }

        existente.setNombre(nombre);
        existente.setDescripcion(datos.getDescripcion());
        existente.setNivelRiesgo(datos.getNivelRiesgo());
        existente.setActivo(datos.getActivo());
        return repositorio.save(existente);
    }

    @Transactional
    public boolean eliminar(UUID id) {
        Alergeno existente = buscarPorId(id);
        repositorio.delete(existente);
        return true;
    }

    public List<Alergeno> buscarPorNombreContainingIgnoreCase(String nombre) {
        return repositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Alergeno> buscarPorNivelRiesgo(NivelRiesgo nivelRiesgo) {
        return repositorio.findByNivelRiesgo(nivelRiesgo);
    }

    public List<Alergeno> buscarPorActivoTrue() {
        return repositorio.findByActivoTrue();
    }
}
