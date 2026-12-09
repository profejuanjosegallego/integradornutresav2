package com.sazon.despensa.validations;

import com.sazon.despensa.models.Despensa;
import com.sazon.despensa.repositories.IDespensaRepositorio;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class SugerenciaValidacion {

    @Autowired
    private IDespensaRepositorio despensaRepositorio;

    public void validarPorcentajeCoincidencia(Double porcentajeCoincidencia) {
        if (porcentajeCoincidencia == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El porcentaje de coincidencia es obligatorio.");
        }
        if (Double.isNaN(porcentajeCoincidencia)
                || porcentajeCoincidencia < 0
                || porcentajeCoincidencia > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El porcentaje de coincidencia debe estar entre 0 y 100 inclusive.");
        }
    }

    public void validarFechaGeneración(LocalDateTime fechaGeneración) {
        if (fechaGeneración == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de generación es obligatoria.");
        }
        if (fechaGeneración.isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de generación no puede ser futura.");
        }
    }

    public void validarDespensaActiva(UUID idDespensa) {
        if (idDespensa == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El id de la despensa es obligatorio.");
        }

        Despensa despensa = despensaRepositorio.findById(idDespensa)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La despensa indicada no existe."));

        if (!Boolean.TRUE.equals(despensa.getActiva())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La despensa indicada no está activa.");
        }
    }
}
