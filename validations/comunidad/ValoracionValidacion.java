package com.sazon.comunidad.validations;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.comunidad.repositories.IValoracionRepositorio;

@Component
public class ValoracionValidacion {

    @Autowired
    private IValoracionRepositorio repositorio;

    
    public void validarPuntuacion(Integer puntuacion) {
        if (puntuacion == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El campo puntuacion es obligatorio y no puede ser nulo.");
        }
        if (puntuacion < 1 || puntuacion > 5) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El campo puntuacion debe estar entre 1 y 5.");
        }
    }

    
    public void validarFecha(LocalDateTime fecha) {
        if (fecha == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El campo fecha es obligatorio y no puede ser nulo.");
        }
        if (fecha.isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El campo fecha no puede ser una fecha futura.");
        }
    }

   
    public void validarUnaPorUsuario(UUID idUsuario, UUID idReceta) {
        if (idUsuario == null || idReceta == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Los campos idUsuario e idReceta son obligatorios.");
        }
        if (repositorio.existsByIdUsuarioAndIdReceta(idUsuario, idReceta)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El usuario ya registró una valoración para esta receta.");
        }
    }
}