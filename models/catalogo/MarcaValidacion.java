package com.sazon.catalogo.validations;

import com.sazon.catalogo.repositories.IMarcaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class MarcaValidacion {

    @Autowired
    private IMarcaRepositorio marcaRepositorio;

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' de la marca es obligatorio y no puede estar vacío."
            );
        }
        String nombreLimpio = nombre.trim();
        if (nombreLimpio.length() < 2 || nombreLimpio.length() > 60) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' de la marca debe tener entre 2 y 60 caracteres."
            );
        }
    }

    public void validarUrlLogo(String urlLogo) {
        // Es opcional: si viene null o vacío, es válido
        if (urlLogo == null || urlLogo.trim().isEmpty()) {
            return;
        }
        String urlLimpia = urlLogo.trim();
        if (!urlLimpia.startsWith("http://") && !urlLimpia.startsWith("https://")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'urlLogo' debe iniciar con http:// o https://."
            );
        }
    }

    public void validarNombreNoRepetido(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio para verificar duplicados."
            );
        }
        if (marcaRepositorio.existsByNombreIgnoreCase(nombre.trim())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' ya está registrado: ya existe una marca con el nombre '" + nombre.trim() + "'."
            );
        }
    }
}