package com.sazon.planificador.validations;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ListaMercadoValidacion {

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio y no puede estar vacío."
            );
        }

        String nombreLimpio = nombre.trim();
        if (nombreLimpio.length() < 3 || nombreLimpio.length() > 60) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' debe tener entre 3 y 60 caracteres."
            );
        }
    }

    public void validarPresupuesto(Double presupuesto) {
        if (presupuesto == null) {
            return;
        }

        if (presupuesto <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'presupuesto' debe ser mayor que 0."
            );
        }
    }

    public void validarPlanExiste(UUID idPlanSemanal) {
        if (idPlanSemanal == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idPlanSemanal' es obligatorio y debe referenciar un PlanSemanal existente."
            );
        }
    }

}
