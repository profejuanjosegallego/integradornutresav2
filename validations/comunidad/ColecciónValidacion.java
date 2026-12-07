package com.sazon.comunidad.validations;

import com.sazon.comunidad.repositories.IColecciónRepositorio;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ColecciónValidacion {

    @Autowired
    private IColecciónRepositorio colecciónRepositorio;

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El nombre de la colección es obligatorio.");
        }
        if (nombre.length() < 3 || nombre.length() > 60) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre de la colección debe tener entre 3 y 60 caracteres.");
        }
    }

    public void validarDescripción(String descripción) {
        if (descripción != null && descripción.length() > 255) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La descripción de la colección no puede superar los 255 caracteres.");
        }
    }

    public void validarNombreNoRepetido(UUID idUsuario, String nombre) {
        validarNombre(nombre);
        if (idUsuario == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El usuario es obligatorio para validar la colección.");
        }
        if (colecciónRepositorio.existsByIdUsuarioAndNombreIgnoreCase(idUsuario, nombre)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre de la colección ya está registrado para este usuario.");
        }
    }
}
