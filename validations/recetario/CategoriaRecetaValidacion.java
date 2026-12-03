package com.example.NutreAppBack2.validations.recetario;

import com.example.NutreAppBack2.repositories.recetario.ICategoriaRecetaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class CategoriaRecetaValidacion {

    @Autowired
    private ICategoriaRecetaRepositorio repositorio;

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (nombre.trim().length() < 3 || nombre.trim().length() > 60) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre debe tener entre 3 y 60 caracteres");
        }
    }

    public void validarDescripcion(String descripcion) {
        if (descripcion != null && descripcion.length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La descripcion no puede tener mas de 255 caracteres");
        }
    }

    public void validarNombreNoRepetido(String nombre) {
        if (repositorio.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre ya está en uso");
        }
    }

}
