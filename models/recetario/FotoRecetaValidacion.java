package com.sazon.recetario.validations;

import com.sazon.recetario.repositories.IFotoRecetaRepositorio;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class FotoRecetaValidacion {

    @Autowired
    private IFotoRecetaRepositorio fotoRecetaRepositorio;

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    public void validarUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }
        String limpia = url.trim();
        if (!limpia.startsWith("http://") && !limpia.startsWith("https://")) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }
    }

    public void validarDescripcion(String descripcion) {
        if (descripcion == null) {
            return;
        }
        if (descripcion.length() > 150) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }
    }

    public void validarUnaSolaPortada(UUID idReceta, Boolean esPortada) {
        if (idReceta == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }
        if (!recetaRepositorio.existsById(idReceta)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }
        if (Boolean.TRUE.equals(esPortada) && fotoRecetaRepositorio.existsByRecetaIdAndEsPortadaTrue(idReceta)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,  
            );
        }
    }
}