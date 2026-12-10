package com.sazon.despensa.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import models.despensa.Despensa;
import repositories.despensa.IDespensaRepositorio;
import validations.despensa.DespensaValidacion;

@Service
public class DespensaServicio {

    @Autowired
    private IDespensaRepositorio repositorio;

    @Autowired
    private DespensaValidacion validacion;

    public Despensa guardar(Despensa datos) {
        validacion.validarNombre(datos.getNombre());
        validacion.validarFechaCreacion(datos.getFechaCreación());
        validacion.validarActiva(datos.getActiva());

        return repositorio.save(datos);
    }

    public Despensa buscarPorId(UUID id) {
        Optional<Despensa> despensaEncontrada = repositorio.findById(id);

        if (despensaEncontrada.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró la despensa con id: " + id);
        }

        return despensaEncontrada.get();
    }

    public List<Despensa> buscarTodos() {
        return repositorio.findAll();
    }

    public Despensa modificar(UUID id, Despensa datos) {

        Despensa despensaExistente = buscarPorId(id);

        validacion.validarNombre(datos.getNombre());
        validacion.validarActiva(datos.getActiva());

        despensaExistente.setNombre(datos.getNombre());
        despensaExistente.setActiva(datos.getActiva());

        return repositorio.save(despensaExistente);
    }

    public boolean eliminar(UUID id) {

        buscarPorId(id);

        repositorio.deleteById(id);
        return true;
    }

    public List<Despensa> buscarPorIdUsuario(UUID idUsuario) {
        return repositorio.findByIdUsuario(idUsuario);
    }

    public List<Despensa> buscarPorIdUsuarioAndActivaTrue(UUID idUsuario) {
        return repositorio.findByIdUsuarioAndActivaTrue(idUsuario);
    }

    public List<Despensa> buscarPorFechaCreaciónBetween(LocalDate desde, LocalDate hasta) {
        return repositorio.findByFechaCreaciónBetween(desde, hasta);
    }

}