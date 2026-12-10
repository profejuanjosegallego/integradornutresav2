package com.sazon.nutricion.validations;

import com.sazon.nutricion.repositories.IInformaciónNutricionalRepositorio;
import com.sazon.nutricion.repositories.IAlérgenoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Component
public class InformaciónNutricionalValidacion {

    @Autowired
    private IInformaciónNutricionalRepositorio informaciónRepositorio;

    @Autowired
    private IAlérgenoRepositorio alérgenoRepositorio;

    public void validarCalorías(Double calorías) {
        if (calorías == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo calorías es obligatorio");
        }
        if (calorías < 0 || calorías > 900) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo calorías debe estar entre 0 y 900");
        }
    }

    public void validarSodioMg(Double sodioMg) {
        if (sodioMg == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo sodioMg es obligatorio");
        }
        if (sodioMg < 0 || sodioMg > 5000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo sodioMg debe estar entre 0 y 5000");
        }
    }

    public void validarProductoSinTabla(UUID idProducto, UUID idAlérgeno) {
        if (idProducto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idProducto es obligatorio");
        }
        if (informaciónRepositorio.existsByIdProducto(idProducto)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idProducto ya tiene una tabla nutricional registrada");
        }
        if (idAlérgeno != null && !alérgenoRepositorio.existsById(idAlérgeno)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idAlergeno no corresponde a un alérgeno existente");
        }
    }
}