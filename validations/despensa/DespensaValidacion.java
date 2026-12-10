package com.sazon.despensa.validations;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.despensa.repositories.IDespensaRepositorio;

@Component
public class DespensaValidacion {

    @Autowired
    private IDespensaRepositorio repositorio;

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio y no puede estar vacío.");
        }

        String nombreLimpio = nombre.trim();
        if (nombreLimpio.length() < 3 || nombreLimpio.length() > 60) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' debe tener entre 3 y 60 caracteres (p. ej. \"Cocina casa\").");
        }
    }

    public void validarFechaCreación(LocalDate fechaCreación) {
        if (fechaCreación == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'fechaCreación' es obligatorio.");
        }

        if (fechaCreación.isAfter(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'fechaCreación' no puede ser una fecha futura.");
        }
    }

    public void validarNombreNoRepetido(UUID idUsuario, String nombre) {
        if (idUsuario == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idUsuario' es obligatorio para validar el nombre de la despensa.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio para verificar duplicados.");
        }

        if (repositorio.existsByIdUsuarioAndNombreIgnoreCase(idUsuario, nombre.trim())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El usuario ya tiene registrada una despensa con el nombre '" + nombre.trim() + "'.");
        }
    }

}