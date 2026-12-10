package com.sazon.nutricion.validations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.nutricion.repositories.IAlérgenoRepositorio;

@Component
public class AlérgenoValidacion {

    private final IAlérgenoRepositorio repositorio;

    @Autowired
    public AlérgenoValidacion(IAlérgenoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del alérgeno es obligatorio.");
        }
        int longitud = nombre.codePointCount(0, nombre.length());
        if (longitud < 3 || longitud > 60) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre del alérgeno debe tener entre 3 y 60 caracteres.");
        }
    }

    public void validarDescripción(String descripción) {
        if (descripción != null && descripción.codePointCount(0, descripción.length()) > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La descripción del alérgeno debe tener como máximo 255 caracteres.");
        }
    }

    public void validarNombreNoRepetido(String nombre) {
        validarNombre(nombre);
        if (repositorio.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un alérgeno con ese nombre.");
        }
    }
}
