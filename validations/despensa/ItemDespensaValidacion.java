package com.sazon.despensa.validations;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import models.despensa.Despensa;
import repositories.despensa.IDespensaRepositorio;

@Component
public class ItemDespensaValidacion {

    @Autowired
    private IDespensaRepositorio despensaRepositorio;

    public void validarCantidad(Double cantidad) {
        if (cantidad == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'cantidad' es obligatorio y no puede ser nulo.");
        }

        if (cantidad <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'cantidad' debe ser mayor que 0.");
        }
    }

    public void validarFechaVencimiento(LocalDate fechaVencimiento) {
        if (fechaVencimiento != null && fechaVencimiento.isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'fechaVencimiento' no puede ser anterior a la fecha actual.");
        }
    }

    public void validarDespensaActiva(UUID idDespensa) {
        if (idDespensa == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idDespensa' es obligatorio para validar la despensa.");
        }

        Optional<Despensa> despensaEncontrada = despensaRepositorio.findById(idDespensa);

        if (despensaEncontrada.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La despensa con id '" + idDespensa + "' no existe.");
        }

        if (despensaEncontrada.get().getActiva() == null || !despensaEncontrada.get().getActiva()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La despensa con id '" + idDespensa + "' no se encuentra activa.");
        }
    }

}