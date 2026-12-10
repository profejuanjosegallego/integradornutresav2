package com.sazon.nutricion.validations;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;

@Component
public class ObjetivoNutricionalValidacion {

    private final IPerfilAlimentarioRepositorio perfilAlimentarioRepositorio;

    @Autowired
    public ObjetivoNutricionalValidacion(IPerfilAlimentarioRepositorio perfilAlimentarioRepositorio) {
        this.perfilAlimentarioRepositorio = perfilAlimentarioRepositorio;
    }

    public void validarMetaCalorías(Integer metaCalorías) {
        if (metaCalorías == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La meta de calorías es obligatoria.");
        }
        if (metaCalorías < 800 || metaCalorías > 6000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La meta de calorías debe estar entre 800 y 6000; se recibió " + metaCalorías + ".");
        }
    }

    public void validarFechaFin(LocalDate fechaFin) {
        if (fechaFin == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de fin es obligatoria.");
        }
    }

    public void validarFechaFin(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de inicio es obligatoria.");
        }
        validarFechaFin(fechaFin);
        if (!fechaFin.isAfter(fechaInicio)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de fin (" + fechaFin + ") debe ser posterior a la fecha de inicio (" + fechaInicio + ").");
        }
    }

    public void validarPerfilExiste(UUID idPerfilAlimentario) {
        if (idPerfilAlimentario == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El id del perfil alimentario es obligatorio.");
        }
        if (!perfilAlimentarioRepositorio.existsById(idPerfilAlimentario)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "No existe un perfil alimentario con el id " + idPerfilAlimentario + ".");
        }
    }

    public void validarDescripción(String descripción) {
        if (descripción == null || descripción.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La descripción del objetivo es obligatoria.");
        }
        int longitud = descripción.strip().codePointCount(0, descripción.strip().length());
        if (longitud < 5 || longitud > 200) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La descripción del objetivo debe tener entre 5 y 200 caracteres.");
        }
    }
}
