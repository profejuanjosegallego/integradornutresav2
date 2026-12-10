package com.example.NutreAppBack2.validations.comunidad;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.repositories.comunidad.IFavoritoRepositorio;
import com.example.NutreAppBack2.repositories.comunidad.IColecciónRepositorio;

@Component
public class FavoritoValidacion {

    @Autowired
    private IFavoritoRepositorio favoritoRepositorio;

    @Autowired
    private IColecciónRepositorio colecciónRepositorio;

    public void validarNota(String nota) {
        if (nota != null && nota.length() > 150) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La nota no puede superar los 150 caracteres"
            );
        }
    }

    public void validarFechaAgregado(LocalDateTime fechaAgregado) {
        if (fechaAgregado == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La fecha de agregado es obligatoria"
            );
        }

        if (fechaAgregado.isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La fecha de agregado no puede ser futura"
            );
        }
    }

    public void validarNoRepetido(
            UUID idUsuario,
            UUID idReceta,
            UUID idColección) {

        if (idUsuario == null || idReceta == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El usuario y la receta son obligatorios"
            );
        }

        if (favoritoRepositorio.existsByIdUsuarioAndIdReceta(
                idUsuario, idReceta)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El usuario ya tiene esta receta en favoritos"
            );
        }

        if (idColección != null &&
                !colecciónRepositorio.existsById(idColección)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La colección indicada no existe"
            );
        }
    }
}