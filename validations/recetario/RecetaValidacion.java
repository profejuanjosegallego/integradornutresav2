package com.sazon.recetario.validations;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.recetario.repositories.ICategoriaRecetaRepositorio;
import com.sazon.recetario.repositories.IRecetaRepositorio;

@Component
public class RecetaValidacion {

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    @Autowired
    private ICategoriaRecetaRepositorio categoriaRecetaRepositorio;

    
    public void validarTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El título de la receta es obligatorio.");
        }

        int longitud = titulo.trim().length();
        if (longitud < 5 || longitud > 120) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El título de la receta debe tener entre 5 y 120 caracteres.");
        }
    }

    
    public void validarTiempoPreparacionMin(Integer tiempoPreparacionMin) {
        if (tiempoPreparacionMin == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El tiempo de preparación en minutos es obligatorio.");
        }

        if (tiempoPreparacionMin < 1 || tiempoPreparacionMin > 600) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El tiempo de preparación debe estar entre 1 y 600 minutos.");
        }
    }

    
    public void validarCategoriaExiste(UUID idCategoriaReceta) {
        if (idCategoriaReceta == null || !categoriaRecetaRepositorio.existsById(idCategoriaReceta)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "La categoría de receta no existe con ID: " + idCategoriaReceta);
        }
    }
}
