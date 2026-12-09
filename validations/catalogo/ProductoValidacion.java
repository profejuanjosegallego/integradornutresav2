package com.sazon.catalogo.validations;

import com.sazon.catalogo.repositories.ICategoríaRepositorio; // Ajusta si en tu proyecto no lleva tilde
import com.sazon.catalogo.repositories.IMarcaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Component
public class ProductoValidacion {

    @Autowired
    private IMarcaRepositorio marcaRepositorio;

    @Autowired
    private ICategoríaRepositorio categoriaRepositorio;

    // 1. Validación de formato: nombre obligatorio, entre 3 y 100 caracteres
    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio y no puede estar vacío."
            );
        }
        int longitud = nombre.trim().length();
        if (longitud < 3 || longitud > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' debe tener entre 3 y 100 caracteres (actual: " + longitud + ")."
            );
        }
    }

    // 2. Validación de formato: precioReferencia obligatorio, mayor que 0
    public void validarPrecioReferencia(Double precioReferencia) {
        if (precioReferencia == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'precioReferencia' es obligatorio."
            );
        }
        if (precioReferencia <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'precioReferencia' debe ser mayor que 0."
            );
        }
    }

    // 3. Validación de negocio: Marca y Categoría deben existir en la BD
    public void validarMarcaYCategoríaExisten(UUID idMarca, UUID idCategoría) {
        if (idMarca == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idMarca' es obligatorio."
            );
        }
        if (idCategoría == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idCategoría' es obligatorio."
            );
        }
        if (!marcaRepositorio.existsById(idMarca)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La Marca con id '" + idMarca + "' no existe en la base de datos."
            );
        }
        if (!categoriaRepositorio.existsById(idCategoría)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La Categoría con id '" + idCategoría + "' no existe en la base de datos."
            );
        }
    }
}